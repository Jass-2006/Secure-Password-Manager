import java.util.ArrayList;
import java.util.Scanner;

public class PasswordManager
{
    private ArrayList<Credential> credentials;

    public PasswordManager()
    {
        credentials = new ArrayList<Credential>();
    }

    public void addCredential(Credential credential)
    {
        credentials.add(credential);
    }

    public void viewCredentials()
    {
        if (credentials.size() == 0)
        {
            System.out.println("No credentials saved.");
        }
        else
        {
            for (int i = 0; i < credentials.size(); i++)
            {
                System.out.println();
                System.out.println(credentials.get(i));
            }
        }
    }

    public void searchCredential(String website)
    {
        boolean found = false;

        for (int i = 0; i < credentials.size(); i++)
        {
            if (credentials.get(i).getWebsite().equalsIgnoreCase(website))
            {
                System.out.println();
                System.out.println(credentials.get(i));
                found = true;
            }
        }

        if (found == false)
        {
            System.out.println("Credential not found.");
        }
    }

    public void updatePassword(String website, String newPassword)
    {
        for (int i = 0; i < credentials.size(); i++)
        {
            if (credentials.get(i).getWebsite().equalsIgnoreCase(website))
            {
                credentials.get(i).setPassword(newPassword);
                System.out.println("Password updated.");
                return;
            }
        }

        System.out.println("Credential not found.");
    }

    public void deleteCredential(String website)
    {
        for (int i = 0; i < credentials.size(); i++)
        {
            if (credentials.get(i).getWebsite().equalsIgnoreCase(website))
            {
                credentials.remove(i);
                System.out.println("Credential deleted.");
                return;
            }
        }

        System.out.println("Credential not found.");
    }

}  