using Microsoft.AspNetCore.Identity;
using System.ComponentModel.DataAnnotations;

namespace deportiva.web.Data.Entity
{
    public enum AppRole
    {
        Client,
        Administrator,
        StaffLogistics // corresponds to "Personal/Logística"
    }

    // Convenience extension to get display names
    public static class AppRoleExtensions
    {
        public static string ToFriendlyString(this AppRole role)
        {
            return role switch
            {
                AppRole.Client => "Client",
                AppRole.Administrator => "Administrator",
                AppRole.StaffLogistics => "Staff/Logistics",
                _ => role.ToString()
            };
        }
    }

    // Application user that extends IdentityUser
    public class ApplicationUser : IdentityUser
    {
        // Optional convenience property (not required by Identity)
        [Display(Name = "Full name")]
        public string FullName { get; set; }

        // You can store a preferred role here (but Identity manages roles separately)
        public string PreferredRole { get; set; }
    }
}
    

