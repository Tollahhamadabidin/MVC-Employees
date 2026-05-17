package service.imp;

import dto.EmployeeCreateRequest;
import dto.EmployeeResponse;
import exceptions.EmployeeException;
import mapper.EmployeeMapper;
import model.Employee;
import repository.EmployeeRepository;
import service.EmployeeService;

import java.util.List;

public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper mapper;

    public EmployeeServiceImpl (EmployeeRepository employeeRepository, EmployeeMapper mapper){
        this.employeeRepository = employeeRepository;
        this.mapper = mapper;
    }


    @Override
    public EmployeeResponse createEmployee(EmployeeCreateRequest request) throws EmployeeException {
        Employee employee = mapper.fromEmployeeCreateRequest(request);

        Employee employee1 =  employeeRepository.save(employee);
        return mapper.toEmployeeResponse(employee1);
    }

    @Override
    public List<EmployeeResponse> getAllEmployee() throws EmployeeException {
        if (employeeRepository.findAll().isEmpty()){
            throw new EmployeeException("No data yet.");
        }

        return employeeRepository.findAll().stream()
                .map(mapper::toEmployeeResponse)
                .toList();
    }

    @Override
    public EmployeeResponse getEmployeeById(Long id) throws EmployeeException {
        return employeeRepository.findAll().stream()
                .filter(employee -> employee.getId().equals(id))
                .map(mapper::toEmployeeResponse)
                .findFirst()
                .orElseThrow(
                        () -> new EmployeeException("Employee not found"));
    }

    @Override
    public EmployeeResponse updateEmployee(Long id, EmployeeCreateRequest request
    ) throws EmployeeException {

        Employee existingEmployee = employeeRepository.findById(id);
        if (existingEmployee == null) {
            throw new EmployeeException("Employee not found!");}

        Employee employee = mapper.fromEmployeeCreateRequest(request);

        Employee updatedEmployee = employeeRepository.update(id, employee);

        return mapper.toEmployeeResponse(updatedEmployee);
    }

@Override
public void deleteEmployeeById(Long id) throws EmployeeException {
    Employee employee = employeeRepository.findById(id);

    if (employee == null) {
        throw new EmployeeException(
                "Employee not found!"
        );
    }

    boolean isDeleted =
            employeeRepository.deleteById(id);

    if (!isDeleted) {
        throw new EmployeeException(
                "Failed to delete employee!"
        );
    }
  }
}
