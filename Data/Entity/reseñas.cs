using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;

namespace deportiva.web.Data.Entity
{
   
    public class Review
    {
        [Key]
        [DatabaseGenerated(DatabaseGeneratedOption.Identity)]
        public int ReviewId { get; set; }  // Primary key

        [Required]
        [ForeignKey("Product")]
        public Guid ProductId { get; set; }  // Foreign key to Product

        [Required]
        [ForeignKey("User")]
        public int UserId { get; set; }  // Foreign key to User

        [Required]
        [Range(1, 5)]
        public int Rating { get; set; }  // Rating between 1 and 5 stars

        [StringLength(500)]
        public string Comment { get; set; }  // Optional text comment

        [Required]
        public DateTime Date { get; set; }  // Date when the review was made

        // Navigation properties
        public virtual Product Product { get; set; }  // Relationship with Product
        public virtual User User { get; set; }  // Relationship with User
    }
}

