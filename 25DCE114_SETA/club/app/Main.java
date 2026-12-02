package club.app;
import club.model.BasicMembership;
import club.model.Freezable;
import club.model.FreezeLimitException;
import club.model.InvalidDurationException;
import club.model.Membership;
import club.model.PremiumMembership;
import java.util.Locale;
public class Main 
{
    public static void main(String[] args) 
    {
        Membership[] memberships = 
        {
                new BasicMembership("Asha", 3),
                new BasicMembership("Ravi"),
                new PremiumMembership("Meera", 6),
                new PremiumMembership("Karan", 12)
        };
        for(Membership membership : memberships) 
        {
            System.out.println("Created: " + membership.receipt());
        }
        try 
        {
            new BasicMembership("Tina", 0);
        } 
        catch(InvalidDurationException exception) 
        {
            System.out.println("Rejected: " + exception.getMessage());
        }
        Membership[] freezeRequests = { memberships[2], memberships[2], memberships[3], memberships[0] };
        int[] requestedDays = {20, 15, 30, 10};
        for (int i = 0; i < freezeRequests.length; i++) 
        {
            Membership membership = freezeRequests[i];
            if (membership instanceof Freezable) 
            {
                Freezable freezable = (Freezable) membership;
                try 
                {
                    freezable.freeze(requestedDays[i]);
                    System.out.println(membership.getName() + ": frozen " + requestedDays[i] + " day(s)");
                } 
                catch(FreezeLimitException exception) 
                {
                    System.out.println(membership.getName() + ": " + exception.getMessage());
                }
            } 
            else 
            {
                System.out.println(membership.getName() + ": freezing not available for " + membership.type());
            }
        }
        double totalFees = 0;
        for(Membership membership : memberships) 
        {
            totalFees += membership.totalFee();
        }
        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.println("Total fees: Rs. " + String.format(Locale.US, "%.2f", totalFees));
    }
}