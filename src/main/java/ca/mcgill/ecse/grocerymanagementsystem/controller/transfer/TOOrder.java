/*PLEASE DO NOT EDIT THIS CODE*/
/*This code was generated using the UMPLE 1.35.0.7523.c616a4dce modeling language!*/

package ca.mcgill.ecse.grocerymanagementsystem.controller.transfer;

// line 94 "../../../../../../../model.ump"
// line 160 "../../../../../../../model.ump"
public class TOOrder
{

  //------------------------
  // MEMBER VARIABLES
  //------------------------

  //TOUser Attributes
  private String customer;
  private String employee;
  private String deadline;
  private String status;
  private int number;
  private int price;

  //------------------------
  // CONSTRUCTOR
  //------------------------

  public TOOrder(int number, String customer, int price, String deadline, String status, String employee)
  {
    this.customer = customer;
    this.employee = employee; 
    this.deadline = deadline;
    this.status = status;
    this.number = number;
    this.price = price;
  }

  //------------------------
  // INTERFACE
  //------------------------

  public String getCustomer()
  {
    return customer;
  }

  public String getEmployee()
  {
    return employee;
  }
  public String getDeadline()
  {
    return deadline;
  }
  public String getStatus()
  {
    return status;
  }
  public int getNumber()
  {
    return number;
  }
  public int getPrice()
  {
    return price;
  }

  public void delete()
  {}


  public String toString()
  {
    return super.toString() + "["+
            "Order Number: " + getNumber()+ "," +
            "Total Price: " + getPrice()+ "," +
            "Customer: " + getCustomer()+ "," +
            "Deadline: " + getDeadline()+ "," +
            "Status: " + getStatus()+ "," + 
            "Employee: " + getEmployee()+ "]";
  }
}