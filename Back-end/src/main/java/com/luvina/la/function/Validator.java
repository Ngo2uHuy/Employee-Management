package com.luvina.la.function;

import com.luvina.la.dto.AddEmployeeDTO;
import com.luvina.la.dto.CertificationByEmployeeDTO;
import com.luvina.la.dto.EmployeDTO;
import com.luvina.la.entity.Employee;
import com.luvina.la.exception.ErrorMessage;
import com.luvina.la.exception.InvalidException;
import com.luvina.la.service.CertificationService;
import com.luvina.la.service.DepartmentService;
import com.luvina.la.service.EmployeeService;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@RequiredArgsConstructor
public class Validator {
    private final DepartmentService departmentService;
    private final EmployeeService employeeService;
    private final CertificationService certificationService;

    /**
     * Validate request get all employees
     *
     * @param employeeName         Tên nhân viên
     * @param departmentId         Id phòng ban
     * @param ordEmployeeName      Sắp xếp theo tên nhân viên
     * @param ordCertificationName Sắp xếp theo tên chứng chỉ
     * @param ordEndDate           Sắp xếp theo ngày kết thúc hiệu lực chứng chỉ
     * @param offset               Vị trí bắt đầu get records
     * @param limit                Giới hạn số records get
     * @throws Exception InvalidException
     */
    public void validateGetEmployees(String employeeName, String departmentId,
                                     String ordEmployeeName, String ordCertificationName,
                                     String ordEndDate, String offset, String limit) throws Exception {
        //Validate parameter [ord_employee_name], [ord_certification_name], [ord_end_date]
        if (ordEmployeeName.equalsIgnoreCase("ASC") ||
                ordEmployeeName.equalsIgnoreCase("DESC") ||
                ordCertificationName.equalsIgnoreCase("ASC") ||
                ordCertificationName.equalsIgnoreCase("DESC") ||
                ordEndDate.equalsIgnoreCase("ASC") ||
                ordEndDate.equalsIgnoreCase("DESC")) {

        } else {
            throw new InvalidException("500", new ErrorMessage("ER021",
                    new ArrayList<>(Arrays.asList("ソートは (ASC, DESC) でなければなりません。"))));
        }

        if (offset.equals("")) {
            offset = String.valueOf(0);
        }
        //Validate parameter [offset]
        if (!FunctionUtils.isPositiveInteger(offset)) {
            throw new InvalidException("500", new ErrorMessage("ER018",
                    new ArrayList<>(Arrays.asList("オフセット", "「画面上の項目名」は半角で入力してください。"))));
        }

        if (limit.equals("")) {
            limit = String.valueOf(5);
        }
        //Validate parameter [limit]
        if (FunctionUtils.isPositiveInteger(limit)) {
        } else {
            throw new InvalidException("500", new ErrorMessage("ER018",
                    new ArrayList<>(Arrays.asList("リミット", "「画面上の項目名」は半角で入力してください。"))));
        }
    }

    /**
     * Validate request create employee
     *
     * @param employeeDTO đối tượng request
     * @throws Exception InvalidException
     */
    public void validateEmployee(EmployeDTO employeeDTO) throws Exception {
        //Validate parameter [employeeLoginId]
        String employeeLoginId =
                (employeeDTO.getEmployeeLoginId() == null) ? null : employeeDTO.getEmployeeLoginId().trim();
        if (employeeLoginId == null) {
            throw new InvalidException("500", new ErrorMessage("ER001",
                    new ArrayList<>(Arrays.asList("アカウント名"))));
        } else if (employeeLoginId.length() > 50) {
            throw new InvalidException("500", new ErrorMessage("ER006",
                    new ArrayList<>(Arrays.asList("アカウント名"))));
        } else if (FunctionUtils.validateString(employeeLoginId) == false) {
            throw new InvalidException("500", new ErrorMessage("ER019",
                    new ArrayList<>(Arrays.asList("アカウント名"))));
        }

        //Validate parameter [employeeName]
        String employeeName = (employeeDTO.getEmployeeName() == null) ? null : employeeDTO.getEmployeeName().trim();
        if (employeeName == null || employeeName.equals("")) {
            throw new InvalidException("500", new ErrorMessage("ER001",
                    new ArrayList<>(Arrays.asList("氏名"))));
        } else if (employeeName.length() > 125) {
            throw new InvalidException("500", new ErrorMessage("ER006",
                    new ArrayList<>(Arrays.asList("氏名"))));
        }

        //Validate parameter [employeeNameKana]
        String employeeNameKana =
                (employeeDTO.getEmployeeNameKana() == null) ? null : employeeDTO.getEmployeeNameKana().trim();
        if (employeeNameKana == null || employeeNameKana.equals("")) {
            throw new InvalidException("500", new ErrorMessage("ER001",
                    new ArrayList<>(Arrays.asList("カタカナ氏名"))));
        } else if (employeeNameKana.length() > 125) {
            throw new InvalidException("500", new ErrorMessage("ER006",
                    new ArrayList<>(Arrays.asList("カタカナ氏名"))));
        } else if (FunctionUtils.isKatakana(employeeNameKana) == false) {
            throw new InvalidException("500", new ErrorMessage("ER009",
                    new ArrayList<>(Arrays.asList("カタカナ氏名"))));
        }

        //Validate parameter [employeeBirthDate]
        String employeeBirthDate =
                (employeeDTO.getEmployeeBirthDate() == null) ? null : employeeDTO.getEmployeeBirthDate().trim();
        if (employeeBirthDate == null || employeeBirthDate.equals("")) {
            throw new InvalidException("500", new ErrorMessage("ER001",
                    new ArrayList<>(Arrays.asList("生年月日"))));
        } else if (FunctionUtils.isValidDateFormat(employeeBirthDate) == false) {
            throw new InvalidException("500", new ErrorMessage("ER005",
                    new ArrayList<>(Arrays.asList("生年月日", "yyyy/MM/dd"))));
        } else if (FunctionUtils.isValidDate(employeeBirthDate) == false) {
            throw new InvalidException("500", new ErrorMessage("ER011",
                    new ArrayList<>(Arrays.asList("生年月日"))));
        }

        //Validate parameter [employeeEmail]
        String employeeEmail =
                (employeeDTO.getEmployeeEmail() == null) ? null : employeeDTO.getEmployeeEmail().trim();
        if (employeeEmail == null || employeeEmail.equals("")) {
            throw new InvalidException("500", new ErrorMessage("ER001",
                    new ArrayList<>(Arrays.asList("メールアドレス"))));
        } else if (employeeEmail.length() > 125) {
            throw new InvalidException("500", new ErrorMessage("ER006",
                    new ArrayList<>(Arrays.asList("メールアドレス"))));
        }

        //Validate parameter [employeeTelephone]
        String employeeTelephone =
                (employeeDTO.getEmployeeTelephone() == null) ? null : employeeDTO.getEmployeeTelephone().trim();
        if (employeeTelephone == null || employeeTelephone.equals("")) {
            throw new InvalidException("500", new ErrorMessage("ER001",
                    new ArrayList<>(Arrays.asList("電話番号"))));
        } else if (employeeTelephone.length() > 50) {
            throw new InvalidException("500", new ErrorMessage("ER006",
                    new ArrayList<>(Arrays.asList("電話番号"))));
        } else if (FunctionUtils.containsMultiByteCharacter(employeeTelephone) == true) {
            throw new InvalidException("500", new ErrorMessage("ER008",
                    new ArrayList<>(Arrays.asList("電話番号"))));
        }

        //Validate parameter [employeeLoginPassword]
        String employeeLoginPassword =
                (employeeDTO.getEmployeeLoginPassword() == null) ? null : employeeDTO.getEmployeeLoginPassword().trim();
        if (employeeLoginPassword == null ) {
            throw new InvalidException("500", new ErrorMessage("ER001",
                    new ArrayList<>(Arrays.asList("パスワード"))));
        }

        //Validate parameter [departmentId]
        String departmentId =
                (employeeDTO.getDepartmentId() == null) ? null : employeeDTO.getDepartmentId().trim();
        if (departmentId == null || departmentId.equals("")) {
            throw new InvalidException("500", new ErrorMessage("ER002",
                    new ArrayList<>(Arrays.asList("グループ"))));
        } else if (FunctionUtils.isPositiveInteger(departmentId) == false) {
            throw new InvalidException("500", new ErrorMessage("ER018",
                    new ArrayList<>(Arrays.asList("グループ"))));
        } else if (departmentService.getDepartment(Long.parseLong(departmentId)) == null) {
            throw new InvalidException("500", new ErrorMessage("ER004",
                    new ArrayList<>(Arrays.asList("グループ"))));
        }

        //Validate parameter [certifications]
        List<CertificationByEmployeeDTO> employeeCertifications = employeeDTO.getCertifications();
        if (employeeCertifications != null) {
            for (CertificationByEmployeeDTO certificationDTO : employeeCertifications) {

                //Validate parameter [certificationId]
                String certificationId =
                        (certificationDTO.getCertificationId() == null) ?
                                null : certificationDTO.getCertificationId().trim();
                if (certificationId == null || certificationId.equals("")) {
                    throw new InvalidException("500", new ErrorMessage("ER001",
                            new ArrayList<>(Arrays.asList("資格"))));
                } else if (FunctionUtils.isPositiveInteger(certificationId) == false) {
                    throw new InvalidException("500", new ErrorMessage("ER018",
                            new ArrayList<>(Arrays.asList("資格"))));
                } else if (certificationService.getCertification(Long.parseLong(certificationId)) == null) {
                    throw new InvalidException("500", new ErrorMessage("ER004",
                            new ArrayList<>(Arrays.asList("資格"))));
                }

                //Validate parameter [certificationStartDate]
                String certificationStartDate = (certificationDTO.getCertificationStartDate() == null) ?
                        null : certificationDTO.getCertificationStartDate().trim();
                if (certificationStartDate == null || certificationStartDate.equals("")) {
                    throw new InvalidException("500", new ErrorMessage("ER001",
                            new ArrayList<>(Arrays.asList("資格交付日"))));
                } else if (FunctionUtils.isValidDateFormat(certificationStartDate) == false) {
                    throw new InvalidException("500", new ErrorMessage("ER005",
                            new ArrayList<>(Arrays.asList("資格交付日", "yyyy/MM/dd"))));
                } else if (FunctionUtils.isValidDate(certificationStartDate) == false) {
                    throw new InvalidException("500", new ErrorMessage("ER001",
                            new ArrayList<>(Arrays.asList("資格交付日"))));
                }

                //Validate parameter [certificationEndDate]
                String certificationEndDate = (certificationDTO.getCertificationEndDate() == null) ?
                        null : certificationDTO.getCertificationEndDate().trim();
                if (certificationEndDate == null || certificationEndDate.equals("")) {
                    throw new InvalidException("500", new ErrorMessage("ER001",
                            new ArrayList<>(Arrays.asList("失効日"))));
                } else if (FunctionUtils.   isValidDateFormat(certificationEndDate) == false) {
                    throw new InvalidException("500", new ErrorMessage("ER005",
                            new ArrayList<>(Arrays.asList("失効日", "yyyy/MM/dd"))));
                } else if (FunctionUtils.isValidDate(certificationEndDate) == false) {
                    throw new InvalidException("500", new ErrorMessage("ER001",
                            new ArrayList<>(Arrays.asList("失効日"))));
                } else if (FunctionUtils.dateCompare(certificationStartDate, certificationEndDate) == false) {
                    throw new InvalidException("500", new ErrorMessage("ER012",
                            new ArrayList<>(Arrays.asList(""))));
                }

                //Validate parameter [certificationScore]
                String certificationScore = (certificationDTO.getEmployeeCertificationScore() == null) ?
                        null : certificationDTO.getEmployeeCertificationScore().trim();
                if (certificationScore == null || certificationScore.equals("")) {
                    throw new InvalidException("500", new ErrorMessage("ER001",
                            new ArrayList<>(Arrays.asList("点数"))));
                } else if (FunctionUtils.isPositiveInteger(certificationScore) == false) {
                    throw new InvalidException("500", new ErrorMessage("ER018",
                            new ArrayList<>(Arrays.asList("点数"))));
                }

            }
        }
    }

    /**
     * Validate get employee
     *
     * @param employeeId id của nhân viên
     *
     * @throws Exception InvalidException
     */
    public void validateGetEmployee(String employeeId) throws Exception {
        //Kiểm tra mã nhân viên có hợp lệ hay không
        if(!FunctionUtils.isPositiveInteger(employeeId)){
            throw new InvalidException("500", new ErrorMessage("ER001",
                    new ArrayList<>(Arrays.asList("ＩＤ"))));
        }
        //Kiểm tra id có tồn tại trong database không
        Employee employee = employeeService.findByEmployeeId(Long.valueOf(employeeId));
        if(employee==null){
            throw new InvalidException("500", new ErrorMessage("ER013",
                    new ArrayList<>(Arrays.asList("ＩＤ"))));
        }
    }

    /**
     * Validate delete employee
     *
     * @param employeeId id của nhân viên
     *
     * @throws Exception InvalidException
     */
    public void validateDeleteEmployee(String employeeId) throws Exception {
        //Kiểm tra mã nhân viên có hợp lệ hay không
        if(!FunctionUtils.isPositiveInteger(employeeId)){
            throw new InvalidException("500", new ErrorMessage("ER001",
                    new ArrayList<>(Arrays.asList("ＩＤ"))));
        }
        //Kiểm tra id có tồn tại trong database không
        Employee employee = employeeService.findByEmployeeId(Long.valueOf(employeeId));
        if(employee==null){
            throw new InvalidException("500", new ErrorMessage("ER014",
                    new ArrayList<>(Arrays.asList("ＩＤ"))));
        }
    }
}
