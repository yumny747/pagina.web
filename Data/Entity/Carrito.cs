using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;

namespace deportiva.web.Data.Entity
{
    public class Cart
    {
        [Key]
        [DatabaseGenerated(DatabaseGeneratedOption.Identity)]
        public int CartId { get; set; } // id_carrito (Primary Key)

        [Required]
        [ForeignKey("User")]
        public int UserId { get; set; } // id_usuario (Foreign Key)

        [Required]
        [Display(Name = "Creation Date")]
        public DateTime CreationDate { get; set; } // fecha_creación

        [Required]
        [StringLength(20)]
        public string Status { get; set; } // estado

        // Navigation property (relation with User)
        public virtual User User { get; set; }
    }
}
    
   
