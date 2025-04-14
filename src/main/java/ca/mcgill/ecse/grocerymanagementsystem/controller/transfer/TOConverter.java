package ca.mcgill.ecse.grocerymanagementsystem.controller.transfer;
import java.util.List;

import ca.mcgill.ecse.grocerymanagementsystem.model.Customer;
import ca.mcgill.ecse.grocerymanagementsystem.model.Employee;
import ca.mcgill.ecse.grocerymanagementsystem.model.Manager;
import ca.mcgill.ecse.grocerymanagementsystem.model.User;
import ca.mcgill.ecse.grocerymanagementsystem.model.UserRole;

public class TOConverter {
    public static TOUser convert(User u) {
        String username = u.getUsername();
        String name = u.getName();
        String phoneNumber = u.getPhoneNumber();
        List<UserRole> rolesList = u.getRoles();
        String roles = "";

        for (int i = 0; i < rolesList.size(); i++) {
            UserRole r = rolesList.get(i);
            if (r instanceof Manager) {
                roles += "Manager";
            } else if (r instanceof Employee) {
                roles += "Employee";
            } else if (r instanceof Customer) {
                roles += "Customer";
            } else {
                roles += "Unknown";
            }

            //add comma if more roles
            if (i < rolesList.size() - 1) {
                roles += ", ";
            }
        }
        return new TOUser(username, name, phoneNumber, roles);
	}
}
