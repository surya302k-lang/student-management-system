package surya.project.sms_backend.mapper;

import surya.project.sms_backend.dto.StudentDto;
import surya.project.sms_backend.entity.Student;

public class StudentMapper {

    public static StudentDto mapToStudentDto(Student student){
    return new StudentDto(
            student.getId(),
            student.getFirstName(),
            student.getLastName(),
            student.getEmail()

    );
    }

    public static Student mapToStudent(StudentDto studentDto){
        return new Student(

                studentDto.getFirstName(),
                studentDto.getLastName(),
                studentDto.getEmail()

        );
    }

}
