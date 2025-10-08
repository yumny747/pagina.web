using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;

namespace deportiva.web.Data.Entity
{
    public class User
    {
        [Key] // Primary key
        [DatabaseGenerated(DatabaseGeneratedOption.Identity)]
        public int UserId { get; set; }

        [Required]
        [StringLength(100)]
        public string Name { get; set; }  

        [Required]
        [EmailAddress]
        [StringLength(150)]
        public string Email { get; set; }  

        [Required]
        [StringLength(255)]
        public string Password { get; set; }  

        [Required]
        [StringLength(50)]
        public string Role { get; set; }  // User role (e.g., Admin, Customer)

        [StringLength(200)]
        public string Address { get; set; }  // User's address

        [StringLength(20)]
        public string Phone { get; set; }  // User's phone number
        public ICollection<Cart> Carts { get; set; }
    }
}



