using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;

namespace deportiva.web.Data.Entity
{

    public class Order
    {
        [Key]
        [DatabaseGenerated(DatabaseGeneratedOption.Identity)]
        public int OrderId { get; set; }   // Primary key

        [Required]
        [ForeignKey("User")]
        public int UserId { get; set; }  // Foreign key to User

        [Required]
        public DateTime Date { get; set; }  // Order date

        [Required]
        [StringLength(50)]
        public string Status { get; set; }   // Order status (e.g., Pending, Shipped, Delivered)

        [Required]
        [Column(TypeName = "decimal(18,2)")]
        public decimal Total { get; set; }   // Order total amount

        // Relationship with User
        public virtual User User { get; set; }
    }
}



