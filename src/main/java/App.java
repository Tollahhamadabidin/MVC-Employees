import controller.EmployeeController;
import database.EmployeeDb;
import mapper.EmployeeMapper;
import repository.EmployeeRepository;
import service.EmployeeService;
import service.imp.EmployeeServiceImpl;
import view.EmployeeView;

public class App {
    static void main() {
        EmployeeView view = new EmployeeView();

//        EmployeeDb db = new EmployeeDb();

        EmployeeMapper mapper = new EmployeeMapper();

        EmployeeRepository repository = new EmployeeRepository();

        EmployeeService service = new EmployeeServiceImpl(repository, mapper);

        EmployeeController controller = new EmployeeController(view, service);

        controller.start();


    }
}
