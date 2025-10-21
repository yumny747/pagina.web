using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;

namespace deportiva.web.Data.Entity
{


    public class Payment
    {
        [Key]
        [DatabaseGenerated(DatabaseGeneratedOption.Identity)]
        public int PaymentId { get; set; }   // Primary key

        [Required]
        [ForeignKey("Order")]
        public int OrderId { get; set; } // Foreign key to Order

        [Required]
        [StringLength(50)]
        public string PaymentMethod { get; set; }  // e.g., Credit Card, Cash, Bank Transfer

        [Required]
        public DateTime Date { get; set; }  // Payment date

        [Required]
        [StringLength(20)]
        public string Status { get; set; }  // e.g., Paid, Pending, Canceled

        // Relationship with the Order entity
        public virtual Order Order { get; set; }
    }
}
        
    

