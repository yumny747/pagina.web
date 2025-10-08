using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;

namespace deportiva.web.Data.Entity
{
    public class OrderDetail
    {
        [Key]
        [DatabaseGenerated(DatabaseGeneratedOption.Identity)]
        public int OrderDetailId { get; set; }  // Primary key

        [Required]
        [ForeignKey("Order")]
        public int OrderId { get; set; }  // Foreign key to Order

        [Required]
        [ForeignKey("Product")]
        public Guid ProductId { get; set; }  // Foreign key to Product

        [Required]
        public int Quantity { get; set; }  // Quantity of the product in the order

        [Required]
        [Column(TypeName = "decimal(18,2)")]
        public decimal UnitPrice { get; set; }  // Price per product unit

        [Required]
        [Column(TypeName = "decimal(18,2)")]
        public decimal Subtotal { get; set; }  // Subtotal = Quantity * UnitPrice

        // Navigation properties
        public virtual Order Order { get; set; }   // Relationship with Order
        public virtual Product Product { get; set; }  // Relationship with Product
    }
}
