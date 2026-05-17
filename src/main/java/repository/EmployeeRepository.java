package repository;

import config.DbConnection;
import database.EmployeeDb;
import model.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository {
//    private final EmployeeDb employeeDb;
//
//    public EmployeeRepository(EmployeeDb employeeDb) {
//        this.employeeDb = employeeDb;
//    }
//
//    public void save(Employee employee) {
//        employeeDb.data().add(employee);
//    }
//
//    public List<Employee> findAll() {
//        return employeeDb.data();
//    }
//
//    public Employee findById(Long id) {
//        return employeeDb.data()
//                .stream()
//                .filter(employee -> employee.getId().equals(id))
//                .findFirst()
//                .orElse(null);
//    }
//
//    public void delete(Employee employee){
//        employeeDb.data().remove(employee);
//    }

    public List<Employee> findAll() {
        List<Employee> employees = new ArrayList<>();
        String sql = "select * from employees";
        try (Connection connection = DbConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                Employee singleRecord = new Employee();
                singleRecord.setId(resultSet.getLong("id"));
                singleRecord.setFirstName(resultSet.getString("first_name"));
                singleRecord.setLastName(resultSet.getString("last_name"));
                singleRecord.setSalary(resultSet.getDouble("salary"));
                singleRecord.setHireDate((resultSet.getDate("hire_date").toLocalDate())
                );

                employees.add(singleRecord);
            }
            return employees;


        } catch (SQLException e) {
            System.out.println("Error find all.");
        }
        return null;
    }

    public  Employee  save (Employee employee){

        String sql = """
                insert into employees (first_name, last_name, salary, hire_date)
                values (?, ?, ?, ?) returning *;
                """;

        Employee singleRecord = new Employee();
        try(Connection connection = DbConnection.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setString(1, employee.getFirstName());
            preparedStatement.setString(2, employee.getLastName());
            preparedStatement.setDouble(3, employee.getSalary());
            preparedStatement.setDate(4, Date.valueOf(employee.getHireDate()));



            try(ResultSet resultSet = preparedStatement.executeQuery()){
                if (resultSet.next()){

                    singleRecord.setId(resultSet.getLong("id"));
                    singleRecord.setFirstName(resultSet.getString("first_name"));
                    singleRecord.setLastName(resultSet.getString("last_name"));
                    singleRecord.setSalary(resultSet.getDouble("salary"));
                    singleRecord.setHireDate((resultSet.getDate("hire_date").toLocalDate())
                    );



                }
            }

        }catch (SQLException e){
            System.out.println("Error insert data");
        }

        return singleRecord;
    }

    public Employee findById(Long id) {

        String sql = "select * from employees where id = ?";

        try (
                Connection connection = DbConnection.getConnection();
                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql)
        ) {

            preparedStatement.setLong(1, id);

            try (ResultSet resultSet =
                         preparedStatement.executeQuery()) {

                if (resultSet.next()) {

                    Employee employee = new Employee();

                    employee.setId(resultSet.getLong("id"));
                    employee.setFirstName(
                            resultSet.getString("first_name")
                    );
                    employee.setLastName(
                            resultSet.getString("last_name")
                    );
                    employee.setSalary(
                            resultSet.getDouble("salary")
                    );
                    employee.setHireDate(
                            resultSet.getDate("hire_date")
                                    .toLocalDate()
                    );

                    return employee;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: Employee not found!");
        }

        return null;
    }


    public Employee update(Long id, Employee employee) {

        String sql = """
            update employees
            set first_name = ?,
                last_name = ?,
                salary = ?,
                hire_date = ?
            where id = ?
            returning *;
            """;

        try (
                Connection connection = DbConnection.getConnection();
                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql)
        ) {

            preparedStatement.setString(1, employee.getFirstName());
            preparedStatement.setString(2, employee.getLastName());
            preparedStatement.setDouble(3, employee.getSalary());
            preparedStatement.setDate(
                    4,
                    Date.valueOf(employee.getHireDate())
            );
            preparedStatement.setLong(5, id);

            try (ResultSet resultSet =
                         preparedStatement.executeQuery()) {

                if (resultSet.next()) {

                    Employee updatedEmployee = new Employee();

                    updatedEmployee.setId(
                            resultSet.getLong("id")
                    );
                    updatedEmployee.setFirstName(
                            resultSet.getString("first_name")
                    );
                    updatedEmployee.setLastName(
                            resultSet.getString("last_name")
                    );
                    updatedEmployee.setSalary(
                            resultSet.getDouble("salary")
                    );
                    updatedEmployee.setHireDate(
                            resultSet.getDate("hire_date")
                                    .toLocalDate()
                    );

                    return updatedEmployee;
                }
            }

        } catch (SQLException e) {
            System.out.println("Failed to update employee");
        }

        return null;
    }

    public boolean deleteById(Long id) {

        String sql = "delete from employees where id = ?";

        try (
                Connection connection = DbConnection.getConnection();
                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql)
        ) {

            preparedStatement.setLong(1, id);

            int rows = preparedStatement.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Failed to delete employee.");
        }

        return false;
    }
}


