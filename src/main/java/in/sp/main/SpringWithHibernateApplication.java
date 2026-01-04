package in.sp.main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import in.sp.main.Dao.Userdao;
import in.sp.main.entities.User;

@SpringBootApplication
public class SpringWithHibernateApplication implements CommandLineRunner {

//we can use the field injection using the setter for non-final variable,we can use constructor injection for final field to achieve immutability
	private final Userdao userDao;

	@Autowired
	public SpringWithHibernateApplication(Userdao userDao) {
		this.userDao = userDao;
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringWithHibernateApplication.class, args);
	}

	@Override
	public void run(String... args) {

		Scanner sc = new Scanner(System.in);
		int choice;

		do {
			System.out.println("\n===== USER MENU =====");
			System.out.println("1. Create User");
			System.out.println("2. Read User");
			System.out.println("3. Update User");
			System.out.println("4. Delete User");
			System.out.println("5. Batch Insert Users");
			System.out.println("6. Batch Update Users");
			System.out.println("7. Find Missing User IDs");
			System.out.println("8. Update ID Sequence");
			System.out.println("9. Display All Users");
			System.out.println("10. Exit Application");
			System.out.println("Enter choice: ");

			choice = sc.nextInt();

			switch (choice) {

			case 1 -> {
				User u = new User();
				System.out.println("Name: ");
				u.setName(sc.next());
				System.out.println("Email: ");
				u.setEmail(sc.next());
				System.out.println("Password: ");
				u.setPassword(sc.next());
				System.out.println("Gender: ");
				u.setGender(sc.next());
				System.out.println("City: ");
				u.setCity(sc.next());

				userDao.save(u);
				System.out.println("User saved");
			}

			case 2 -> {
				System.out.print("Enter ID: ");
				User user = userDao.getById(sc.nextLong());
				if (user != null) {
					System.out.println(
							"User details---------------------------------------------------------------------------------------");
					System.out.println(user.getName() + "\n" + user.getEmail() + "\n" + user.getGender() + "\n"
							+ user.getPassword() + "\n" + user.getCity());
				} else {
					System.out.println("User not found");
				}
			}

			case 3 -> {
				System.out.print("Enter ID: ");
				User updateUser = userDao.getById(sc.nextLong());
				if (updateUser != null) {
					System.out.println("New City: ");
					updateUser.setCity(sc.next());
					userDao.update(updateUser);
					System.out.println("Updated");
				}
			}

			case 4 -> {
				System.out.print("Enter ID: ");
				User deleteUser = userDao.getById(sc.nextLong());
				if (deleteUser != null) {
					userDao.delete(deleteUser);
					System.out.println("Deleted");
				}
			}
			case 5 -> {
				System.out.println("How many users to insert? ");
				int n = sc.nextInt();
				List<User> users = new ArrayList<>();
				for (int i = 0; i < n; i++) {
					System.out.println("User:" + (i + 1));
					User u = new User();
					System.out.println("Enter Name: ");
					u.setName(sc.next());
					System.out.println("Enter Email: ");
					u.setEmail(sc.next());
					System.out.println("Enter Password: ");
					u.setPassword(sc.next());
					System.out.println("Enter Gender: ");
					u.setGender(sc.next());
					System.out.println("Enter City: ");
					u.setCity(sc.next());
					users.add(u);
				}

				userDao.saveUsersInBatch(users);

				System.out.println("Batch insert completed.");

			}
			case 6 -> {
				System.out.print("How many users to update? ");
				int n = sc.nextInt();
				List<User> users = new ArrayList<>();
				for (int i = 0; i < n; i++) {
					System.out.println("Enter ID of user to update: ");
					User u = userDao.getById(sc.nextLong());
					if (u != null) {
						System.out.println("New City: ");
						u.setCity(sc.next());
						users.add(u);
					}
				}
				userDao.updateUsersInBatch(users);
				System.out.println("Batch update completed.");
			}

			case 7 -> {
				List<Long> missingIds = userDao.findMissingId();
				if (missingIds.isEmpty()) {
					System.out.println("No missing IDs found.");
				} else {
					System.out.println("Missing User IDs: " + missingIds);
				}
			}

			case 8 -> {
				userDao.updateSequence();
				System.out.println("User ID sequence updated successfully.");
			}
			case 9 -> {
			    List<User> users = userDao.getAllUsers();

			           if (users.isEmpty()) {
			            System.out.println("No users found.");
			        } else {
			        	
			            System.out.println(
			            "------------------------------------------------------------------------------------------------------------------------|\n"+	
			            "ID | Name                           | Email                           | Gender      | City                              |\n"+
			            "------------------------------------------------------------------------------------------------------------------------|"
			        );

			        for (User u : users) {
			            System.out.println(u.getId() +"  | " +u.getName() +"                              | " +u.getEmail() +"                     | " +u.getGender() +"           | " +u.getCity());
			            System.out.println("------------------------------------------------------------------------------------------------------------------------|");
			        }
			    }
			}


			case 10 -> System.out.println("Exit");
			default -> System.err.println("you entered wrong choice........??");

			}

		} while (choice != 10);
	

		sc.close();
	

	
	
	}
}


/*
 select * from user1;
drop table user1;
-- Drop old sequence if exists
DROP SEQUENCE IF EXISTS user_sequence;

-- Create sequence with increment = 10
CREATE SEQUENCE user_sequence
START WITH 1
INCREMENT BY 10;

SELECT * FROM user_sequence;

SELECT generate_series(1, (SELECT MAX(id) FROM user1)) AS possible_id
EXCEPT
SELECT id FROM user1
ORDER BY possible_id; 
  
 */
 