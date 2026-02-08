using MongoDB.Bson;
using MongoDB.Bson.Serialization.Attributes;

namespace mongo.Entities
{
    [BsonIgnoreExtraElements]
    public class Category
    {
        [BsonId]
        public ObjectId Id { get; set; } // Unique identifier for the category
        public string Name { get; set; }  // Name of the category
    }
}