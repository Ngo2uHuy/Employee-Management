/*
 * Copyright(C) 2023 Luvina Software Company
 *
 * EmployeeController.java, June 29, 2023 ng2uhuy
 */
package com.luvina.la.controller;

import com.luvina.la.dto.EmployeDTO;
import com.luvina.la.dto.EmployeeDTO;
import com.luvina.la.entity.Employee;
import com.luvina.la.entity.EmployeeCertification;
import com.luvina.la.exception.ErrorMessage;
import com.luvina.la.exception.InvalidException;
import com.luvina.la.function.FunctionUtils;
import com.luvina.la.function.Validator;
import com.luvina.la.service.CertificationService;
import com.luvina.la.service.DepartmentService;
import com.luvina.la.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * Xử lý các api liên quan đến employee
 *
 * @author ng2uhuy
 */
@Controller
@RequestMapping("/employee")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;
    private final DepartmentService departmentService;
    private final CertificationService certificationService;

    /**
     * Api lấy danh sách nhân viên
     *
     * @param employeeName         Tên nhân viên
     * @param departmentId         Id phòng ban
     * @param ordEmployeeName      Sắp xếp theo tên nhân viên
     * @param ordCertificationName Sắp xếp theo tên chứng chỉ
     * @param ordEndDate           Sắp xếp theo ngày kết thúc hiệu lực chứng chỉ
     * @param offset               Vị trí bắt đầu get records
     * @param limit                Giới hạn số records get
     * @return response danh sách nhân viên
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getEmployees(
            @RequestParam(value = "employee_name", required = false, defaultValue = "") String employeeName,
            @RequestParam(value = "department_id", required = false, defaultValue = "") String departmentId,
            @RequestParam(value = "ord_employee_name", defaultValue = "ASC") String ordEmployeeName,
            @RequestParam(value = "ord_certification_name", defaultValue = "ASC") String ordCertificationName,
            @RequestParam(value = "ord_end_date", defaultValue = "ASC") String ordEndDate,
            @RequestParam(value = "offset", defaultValue = "0") String offset,
            @RequestParam(value = "limit", defaultValue = "20") String limit
    ) throws Exception {

        //Validate request get all employees
        Validator validator = new Validator(this.departmentService, this.employeeService, this.certificationService);
        validator.validateGetEmployees(employeeName, departmentId,
                ordEmployeeName, ordCertificationName, ordEndDate, offset, limit);

        try {
            Map<String, Object> response = new HashMap<>();
            response.put("code", "200");
            response.put("totalRecords", employeeService.getTotalEmployeeCount(employeeName, departmentId));

            List<Map<String, Object>> employees = new ArrayList<>();

            List<EmployeeDTO> employeeDTOs = employeeService.getEmployees(employeeName, departmentId,
                    ordEmployeeName, ordCertificationName, ordEndDate, offset, limit);
            for (EmployeeDTO employeeDTO : employeeDTOs) {
                Map<String, Object> employee = new HashMap<>();
                employee.put("employeeId", employeeDTO.getEmployeeId());
                employee.put("employeeName", employeeDTO.getEmployeeName());
                employee.put("employeeBirthDate", employeeDTO.getEmployeeBirthDate());
                employee.put("departmentName", employeeDTO.getDepartmentName());
                employee.put("employeeEmail", employeeDTO.getEmployeeEmail());
                employee.put("employeeTelephone", employeeDTO.getEmployeeTelephone());
                employee.put("certificationName", employeeDTO.getCertificationName());
                employee.put("endDate", employeeDTO.getEndDate());
                employee.put("score", employeeDTO.getScore());
                employees.add(employee);
            }

            response.put("employees", employees);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            throw new InvalidException("500", new ErrorMessage("ER015",
                    new ArrayList<>(Arrays.asList("システムエラーが発生しました。"))));
        }

    }

    /**
     * Thêm mới nhân viên
     *
     * @param employeeDTO dữ liệu request
     * @return thông tin nhân viên vừa thêm
     * @throws Exception
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createEmployee(@RequestBody EmployeDTO employeeDTO) throws
            Exception {
        if (employeeService.getEmployeeByEmployeeLoginId(employeeDTO.getEmployeeLoginId()) != null) {
            throw new InvalidException("500", new ErrorMessage("ER003",
                    new ArrayList<>(Arrays.asList("アカウント名"))));
        }
        if (employeeDTO.getEmployeeLoginPassword().equals("")) {
            throw new InvalidException("500", new ErrorMessage("ER001",
                    new ArrayList<>(Arrays.asList("パスワード"))));
        }
        if (employeeDTO.getEmployeeLoginPassword().length() > 50 || employeeDTO.getEmployeeLoginPassword().length() < 8) {
            throw new InvalidException("500", new ErrorMessage("ER007",
                    new ArrayList<>(Arrays.asList("パスワード", "8", "50"))));
        }
        //Validate employeeDTO
        Validator validator = new Validator(this.departmentService, this.employeeService, this.certificationService);
        validator.validateEmployee(employeeDTO);

        try {
            Map<String, Object> response = new HashMap<>();
            response.put("code", "200");
            response.put("employeeId", employeeService.addEmployee(employeeDTO).getEmployeeId());

            List<Map<String, Object>> message = new ArrayList<>();
            Map<String, Object> mess = new HashMap<>();
            mess.put("code", "MSG001");
            mess.put("params", Arrays.asList());
            message.add(mess);

            response.put("message", message);

            return ResponseEntity.ok(response);
        } catch (
                Exception e) {
            throw new InvalidException("500", new ErrorMessage("ER015",
                    new ArrayList<>(Arrays.asList())));
        }
    }

    /**
     * Lấy thông tin nhân viên theo id
     *
     * @param employeeId id của nhân viên
     * @return thông tin nhân viên theo dạng json
     * @throws Exception InvalidException
     */
    @GetMapping("/detail/{employeeId}")
    public ResponseEntity<Map<String, Object>> getEmployeeById(@PathVariable("employeeId") String employeeId)
            throws Exception {
        //validate
        Validator validator = new Validator(this.departmentService, this.employeeService, this.certificationService);
        validator.validateGetEmployee(employeeId);

        try {
            Employee employee = employeeService.findByEmployeeId(Long.valueOf(employeeId));
            Map<String, Object> response = new HashMap<>();
            response.put("code", "200");
            response.put("employeeId", employee.getEmployeeId());
            response.put("employeeName", employee.getEmployeeName());
            response.put("employeeBirthDate", FunctionUtils.formatDate(employee.getEmployeeBirthDate()));
            response.put("departmentId", employee.getDepartment().getDepartmentId());
            response.put("departmentName", employee.getDepartment().getDepartmentName());
            response.put("employeeEmail", employee.getEmployeeEmail());
            response.put("employeeTelePhone", employee.getEmployeeTelephone());
            response.put("employeeNameKana", employee.getEmployeeNameKana());
            response.put("employeeLoginId", employee.getEmployeeLoginId());
            if (employee.getEmployeeCertifications().size() > 0) {
                response.put("certifications", formatCertifications(employee.getEmployeeCertifications()));
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            throw new InvalidException("500", new ErrorMessage("ER013",
                    new ArrayList<>(Arrays.asList())));
        }
    }

    /**
     * Tạo list certification dạng json
     *
     * @param certifications danh sách certifications
     * @return list dạng json
     */
    private List<Map<String, Object>> formatCertifications(List<EmployeeCertification> certifications) {
        List<Map<String, Object>> formattedCertifications = new ArrayList<>();
        for (EmployeeCertification certification : certifications) {
            Map<String, Object> certificationMap = new HashMap<>();
            certificationMap.put("certificationId", certification.getCertification().getCertificationId());
            certificationMap.put("certificationName", certification.getCertification().getCertificationName());
            certificationMap.put("certificationStartDate", FunctionUtils.formatDate(certification.getStartDate()));
            certificationMap.put("certificationEndDate", FunctionUtils.formatDate(certification.getEndDate()));
            certificationMap.put("employeeCertificationScore", certification.getScore());
            formattedCertifications.add(certificationMap);
        }
        return formattedCertifications;
    }

    /**
     * @param employeeId id của nhân viên
     * @return thông tin response trả về
     * @throws Exception InvalidException
     */
    @DeleteMapping("/{employeeId}")
    public ResponseEntity<Map<String, Object>> deleteByEmployeeId(@PathVariable("employeeId") String employeeId)
            throws Exception {
        //validate
        Validator validator = new Validator(this.departmentService, this.employeeService, this.certificationService);
        validator.validateDeleteEmployee(employeeId);


        boolean deleted = employeeService.deleteEmployeeAndCertifications(Long.valueOf(employeeId));
        if (deleted) {
            Map<String, Object> response = new HashMap<>();
            response.put("code", "200");
            response.put("employeeId", employeeId);
            List<Map<String, Object>> message = new ArrayList<>();
            Map<String, Object> mess = new HashMap<>();
            mess.put("code", "MSG003");
            mess.put("params", Arrays.asList());
            message.add(mess);
            response.put("message", message);
            return ResponseEntity.ok(response);
        } else {
            Map<String, Object> responseBody = new HashMap<>();
            responseBody.put("code", "500");
            responseBody.put("employeeId", employeeId);
            Map<String, Object> message = new HashMap<>();
            message.put("code", "ER015");
            message.put("params", new String[]{});
            responseBody.put("message", message);
            return new ResponseEntity<>(responseBody, HttpStatus.OK);
        }
    }

    /**
     * Lấy id nhân viên theo login id
     *
     * @param employeeLoginId login id của nhân viên
     * @return thông tin nhân viên
     */
    @GetMapping("/login/{employeeLoginId}")
    public ResponseEntity<Long> getEmployeeIdByLoginId(@PathVariable String employeeLoginId) {
        Optional<Employee> employee = employeeService.findByEmployeeLoginId(employeeLoginId);
        return employee.map(value -> new ResponseEntity<>(value.getEmployeeId(), HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    /**
     * Update nhân viên và các chứng chỉ của nhân viên đó nếu có
     *
     * @param employeeDTO thông tin đối tượng cần update
     * @return ResponseEntity<Map < String, Object>> thông tin response trả về của đối tượng
     * @throws Exception ngoại lệ xảy ra theo file thiết kế
     */
    @PutMapping()
    public ResponseEntity<Map<String, Object>> updateEmployee(@RequestBody EmployeDTO employeeDTO) throws Exception {
        //Validate employeeId
        String employeeId =
                (employeeDTO.getEmployeeId() == null) ? null : employeeDTO.getEmployeeId().trim();
        if (employeeId == null) {
            throw new InvalidException("500", new ErrorMessage("ER001",
                    new ArrayList<>(Arrays.asList("ＩＤ"))));
        }
        //Kiểm tra id có tồn tại trong database không
        Employee employee = employeeService.findByEmployeeId(Long.valueOf(employeeId));
        if (employee == null) {
            throw new InvalidException("500", new ErrorMessage("ER013",
                    new ArrayList<>(Arrays.asList("ＩＤ"))));
        }
        if (!employeeDTO.getEmployeeLoginPassword().equals("")) {
            if( employeeDTO.getEmployeeLoginPassword().length() > 50 || employeeDTO.getEmployeeLoginPassword().length() < 8){
                throw new InvalidException("500", new ErrorMessage("ER007",
                        new ArrayList<>(Arrays.asList("パスワード", "8", "50"))));
            }
        }
        //Validate employeeDTO
        Validator validator = new Validator(this.departmentService, this.employeeService, this.certificationService);
        validator.validateEmployee(employeeDTO);

        try {
            Map<String, Object> response = new HashMap<>();
            response.put("code", "200");
            response.put("employeeId", employeeService.updateEmployee(employeeDTO).getEmployeeId());

            List<Map<String, Object>> message = new ArrayList<>();
            Map<String, Object> mess = new HashMap<>();
            mess.put("code", "MSG002");
            mess.put("params", Arrays.asList());
            message.add(mess);

            response.put("message", message);

            return ResponseEntity.ok(response);
        } catch (
                Exception e) {
            throw new InvalidException("500", new ErrorMessage("ER015",
                    new ArrayList<>(Arrays.asList())));

        }
    }
}
