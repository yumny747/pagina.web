using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;

namespace deportiva.web.Data.Entity
{
    public class Product
    {
        [Key]
        public Guid ProductId { get; set; }  // Primary key (GUID)

        [Required]
        [StringLength(100)]
        public string Name { get; set; }  // Product name

        [StringLength(500)]
        public string Description { get; set; }  // Product description

        [Required]
        [Column(TypeName = "decimal(18,2)")]
        public decimal Price { get; set; }  // Product price

        [Required]
        public int Stock { get; set; }  // Quantity in stock

        [StringLength(50)]
        public string Category { get; set; }  // Product category

        [StringLength(50)]
        public string Brand { get; set; }  // Product brand

        [StringLength(10)]
        public string Size { get; set; }  // Product size

        [StringLength(30)]
        public string Color { get; set; }  // Product color

        [StringLength(200)]
        public string Photo { get; set; }  // URL or file path to product image
    }
}


