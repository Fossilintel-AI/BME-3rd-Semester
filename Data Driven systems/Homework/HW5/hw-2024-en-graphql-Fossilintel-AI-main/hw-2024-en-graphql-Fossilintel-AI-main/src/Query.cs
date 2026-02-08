using System;
using System.Collections.Generic;
using System.Linq;
using graphql.server.Entities;
using HotChocolate;
using HotChocolate.Data;
using Microsoft.EntityFrameworkCore;

namespace graphql.server;

public class Query
{
     public IEnumerable<Product> GetProducts([Service] AdatvezDbContext dbContext)
    {
        // Ensure dbContext is not null for safety
        if (dbContext == null) 
            throw new ArgumentNullException(nameof(dbContext));

        // Retrieve products with their associated categories
        var productsWithCategories = dbContext.Products
            .Include(p => p.Category) // Assuming 'Category' is the navigation property
            .ToList();

        return productsWithCategories;
    }

    public IEnumerable<Product> ProductsByCategory([Service]AdatvezDbContext dbContext, string categoryName)
    {
        if (string.IsNullOrEmpty(categoryName))
            throw new ArgumentNullException(nameof(categoryName));
        
        if(dbContext == null)
            throw new ArgumentNullException(nameof(dbContext));

        var productsOfCategoryName = dbContext.Products
            .Where(p => p.Category.Name == categoryName) // Use Where for filtering
            .ToList();
        
        return productsOfCategoryName;

    }

    [UseProjection]
    public IQueryable<Order> GetOrders([Service] AdatvezDbContext dbContext)
    {
        if(dbContext == null)
            throw new ArgumentNullException(nameof(dbContext));

        var orders = dbContext.Orders
            .Include(o => o.CustomerSite)
            .ThenInclude(o => o.Customer)
            .Include(o => o.OrderItems)
            .ThenInclude(oi => oi.Product)
            .ThenInclude(p => p.Category)
           ;

        return orders;
    }
}