public static void main(String[] args)
    {
        PasswordManager manager = new PasswordManager();

        Scanner input = new Scanner(System.in);

        int choice = 0;

        while (choice != 6)
        {
            System.out.println();
            System.out.println("===== Secure Password Manager =====");
            System.out.println("1. Add Credential");
            System.out.println("2. View Credentials");
            System.out.println("3. Search Credential");
            System.out.println("4. Update Password");
            System.out.println("5. Delete Credential");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1)
            {
                System.out.print("Enter website: ");
                String website = input.nextLine();

                System.out.print("Enter username: ");
                String username = input.nextLine();

                System.out.print("Enter password: ");
                String password = input.nextLine();

                Credential credential =
                    new Credential(website, username, password);

                manager.addCredential(credential);

                System.out.println("Credential added.");
            }
            else if (choice == 2)
            {
                manager.viewCredentials();
            }
            else if (choice == 3)
            {
                System.out.print("Enter website: ");
                String website = input.nextLine();

                manager.searchCredential(website);
            }
            else if (choice == 4)
            {
                System.out.print("Enter website: ");
                String website = input.nextLine();

                System.out.print("Enter new password: ");
                String password = input.nextLine();

                manager.updatePassword(website, password);
            }
            else if (choice == 5)
            {
                System.out.print("Enter website: ");
                String website = input.nextLine();

                manager.deleteCredential(website);
            }
            else if (choice == 6)
            {
                System.out.println("Goodbye!");
            }
            else
            {
                System.out.println("Invalid choice.");
            }
        }

        input.close();
    }
