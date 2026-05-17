package controller;

import dto.EmployeeCreateRequest;
import dto.EmployeeResponse;
import exceptions.EmployeeException;
import service.EmployeeService;
import view.EmployeeView;

import java.util.List;

public class EmployeeController {
    private final EmployeeView view;
    private final EmployeeService service;

    public EmployeeController (EmployeeView view, EmployeeService service){
        this.view = view;
        this.service = service;
    }

    public void  create (){
        EmployeeCreateRequest request = view.createEmployee();

        EmployeeResponse response = service.createEmployee(request);

        view.displayEmployeeResponse(response, "Create Employee");



    }

    public void update(){
            try {
                Long id = view.inputId();
                EmployeeCreateRequest request = view.createEmployee();
                EmployeeResponse response = service.updateEmployee(id, request);
                view.displayEmployeeResponse(response, "Update Employee");
            }catch (EmployeeException e){
                System.out.println("Info: " + e.getMessage());
            }
    }

    public void getAll(){

        try {

            List<EmployeeResponse> responseList = service.getAllEmployee();

            view.displayTableEmployee(responseList);

        } catch (EmployeeException e){

            System.out.println("Info: " + e.getMessage());
        }
    }

    public void getById(){
        Long id = view.inputId();
        EmployeeResponse response = service.getEmployeeById(id);

        view.displayEmployeeResponse(response, "Employee Detail");
    }

    public void  delete(){
        try {
               Long id = view.inputId();

               service.deleteEmployeeById(id);

               System.out.println("Employee delete has successfully");
           }catch (EmployeeException e){
               System.out.println("Info : " + e.getMessage());
       }
    }



    public void start(){
        while (true){
            int option = view.showMenuAndGetOption();
            if (option == 0){
                System.out.println("! Exiting ....");
                System.exit(0);
            }
            switch (option){
                case 1 -> create();
                case 2 -> update();
                case 3 -> getAll();
                case 4 ->
                {
                    try {
                        getById();
                    }catch (EmployeeException e){
                        System.out.println("Info: " + e.getMessage());
                    }
                }
                case 5 -> delete();
                default -> System.out.println("! Invalid option.");
            }
        }

    }
}
