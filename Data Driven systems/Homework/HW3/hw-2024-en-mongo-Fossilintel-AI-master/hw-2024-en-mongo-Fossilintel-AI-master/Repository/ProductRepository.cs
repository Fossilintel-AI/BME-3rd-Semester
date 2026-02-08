using System;
using mongo.Entitites;
using MongoDB.Bson;
using MongoDB.Driver;

namespace mongo
{
    public class ProductRepository : IProductRepository
    {
        private readonly IMongoCollection<Product> productCollection;

        // Keep the constructor and the field as-is
        public ProductRepository(IMongoDatabase database)
        {
            this.productCollection = database.GetCollection<Product>("products");
        }

        public (string, double?) ProductWithLargestTotalValue(ObjectId categoryId)
        {
            throw new NotImplementedException();
        }

        public double GetAllProductsCumulativeVolume()
        {
            throw new NotImplementedException();
        }

        public Product InsertProduct(string name, string category, int vat)
        {
            throw new NotImplementedException();
        }
    }
}
