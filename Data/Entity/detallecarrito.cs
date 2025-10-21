using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;

namespace deportiva.web.Data.Entity
{
    public class CartDetail
    {
        [Key]
        [DatabaseGenerated(DatabaseGeneratedOption.Identity)]
        public int CartDetailId { get; set; }  // Primary key

        [Required]
        [ForeignKey("Cart")]
        public int CartId { get; set; }  // Foreign key to Cart

        [Required]
        [ForeignKey("Product")]
        public Guid ProductId { get; set; }  // Foreign key to Product

        [Required]
        public int Quantity { get; set; }  // Quantity of the product

        [Required]
        [Column(TypeName = "decimal(18,2)")]
        public decimal Subtotal { get; set; }  // Subtotal = Quantity * Product.Price

        // Relationships
        public virtual Cart Cart { get; set; }    // Navigation property to Cart
        public virtual Product Product { get; set; }  // Navigation property to Product
    }
}

