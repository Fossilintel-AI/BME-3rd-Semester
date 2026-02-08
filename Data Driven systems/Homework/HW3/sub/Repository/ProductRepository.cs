using System;
using mongo.Entities;
using mongo.Entitites;
using MongoDB.Bson;
using MongoDB.Driver;

namespace mongo
{
    public class ProductRepository : IProductRepository
    {
        private readonly IMongoCollection<Product> productCollection;
        
        private readonly IMongoCollection<Category> categoryCollection; // This is the Category collection


        // Keep the constructor and the field as-is
        public ProductRepository(IMongoDatabase database)
        {
            this.productCollection = database.GetCollection<Product>("products");
            this.categoryCollection = database.GetCollection<Category>("categories");
        }

        public (string, double?) ProductWithLargestTotalValue(ObjectId categoryId)
        {
            var highestValueProduct = productCollection.Aggregate()
                .Match(p => p.CategoryID == categoryId)
                .Project(p => new
                {
                    p.Name,
                    TotalValue = p.Price * (p.Stock ?? 0) 
                })
                .SortByDescending(p => p.TotalValue)
                .Limit(1)
                .FirstOrDefault();

            return highestValueProduct != null ? (highestValueProduct.Name, highestValueProduct.TotalValue) : (null, null);
        }

        public double GetAllProductsCumulativeVolume()
        {
            throw new NotImplementedException();
        }

        public Product InsertProduct(string name, string category, int vat)
        {
            if (productCollection.Find(p => p.Name == name).Any())
            {
                throw new ArgumentException("A product with this name already exists.");
            }

            var categoryDoc = categoryCollection.Find(c => c.Name == category).FirstOrDefault();
            if (categoryDoc == null)
            {
                throw new ArgumentException("The specified category is not found.");
            }

            var existingVATProduct = productCollection
                .Find(p => p.VAT != null && p.VAT.Percentage == vat && p.Name != name)
                .FirstOrDefault();

            string vatName = existingVATProduct?.VAT?.Name ?? "VAT";

            var newVAT = new VAT
            {
                Name = vatName,
                Percentage = vat
            };

            var newProduct = new Product
            {
                ID = ObjectId.GenerateNewId(),
                CategoryID = categoryDoc.Id,
                Name = name,
                Price = 0.0, // Default price
                Stock = 0,   // Default stock
                VAT = newVAT
            };

            productCollection.InsertOne(newProduct);
            return newProduct;
        
        
        }
    }
}
