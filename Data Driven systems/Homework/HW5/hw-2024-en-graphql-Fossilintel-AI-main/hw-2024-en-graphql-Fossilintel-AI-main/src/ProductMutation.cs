using System;
using System.Collections.Generic;
using System.Linq;
using System.Threading.Tasks;
using graphql.server.Entities;
using HotChocolate;
using HotChocolate.Data;
using Microsoft.EntityFrameworkCore;

namespace graphql.server;

public class ProductMutation
{

    [UseProjection]
    public IQueryable<Product> IncreaseProductPricesByCategory([Service] AdatvezDbContext dbContext,
        string categoryName, double priceIncrease)
    {
        if (string.IsNullOrEmpty(categoryName))
            throw new ArgumentNullException(nameof(categoryName));
        
        if(dbContext == null)
            throw new ArgumentNullException(nameof(dbContext));
        
        if (priceIncrease <= 0)
            throw new ArgumentException("Price increase must be greater than 0.", nameof(priceIncrease));

        var ProductsCategory = dbContext.Products
            .Where(p => p.Category.Name == categoryName);
            
        if (!ProductsCategory.Any())
            throw new ArgumentException($"No products found for the category: {categoryName}");
        
        foreach (var p in ProductsCategory)
        {
            p.Price += priceIncrease;
           
        }
        dbContext.SaveChanges();
        
        return ProductsCategory;
    }

    [UseProjection]
    public async  Task<Order> CreateOrder([Service] AdatvezDbContext dbContext, List<string>  productNames, List<int>  quantities)
    {
        if (productNames == null || !productNames.Any())
            throw new ArgumentException( nameof(productNames));
        if (quantities == null || !quantities.Any())
            throw new ArgumentException( nameof(quantities));
        if (productNames.Count != quantities.Count)
            throw new ArgumentException();
        
        var newOrder = new Order
        {
            Date    = DateTime.UtcNow,
            OrderItems = new List<OrderItem>()
        };
        
        // Add order items
        for (int i = 0; i < productNames.Count; i++)
        {
            string productName = productNames[i];
            int quantity = quantities[i];

            var product = await dbContext.Products.FirstOrDefaultAsync(p => p.Name == productName);

            if (product == null)
                throw new ArgumentException($"Product '{productName}' not found.");

            newOrder.OrderItems.Add(new OrderItem
            {
                Product = product,
                Amount = quantity
            });
        }
 
        // Save the new order
        dbContext.Orders.Add(newOrder);
        dbContext.SaveChanges();
        return newOrder;


    }

}