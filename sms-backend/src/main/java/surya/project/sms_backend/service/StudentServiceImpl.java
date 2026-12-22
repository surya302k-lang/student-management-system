package surya.project.sms_backend.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import surya.project.sms_backend.dto.StudentDto;
import surya.project.sms_backend.entity.Student;
import surya.project.sms_backend.exception.ResourceNotFoundException;
import surya.project.sms_backend.mapper.StudentMapper;
import surya.project.sms_backend.repository.StudentRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class StudentServiceImpl implements StudentService{

    private StudentRepository studentRepository;

    @Override
    public StudentDto createStudent(StudentDto studentDto) {

        Student student = StudentMapper.mapToStudent(studentDto);
        Student createStudent = studentRepository.save(student);
        return StudentMapper.mapToStudentDto(createStudent);
    }

    @Override
    public StudentDto getStudentById(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student is not exist with given id:" + studentId));
        return StudentMapper.mapToStudentDto(student);
    }

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();

        return students.stream().map(student ->  StudentMapper.mapToStudentDto(student)).collect(Collectors.toList());
    }

    @Override
    public StudentDto updateStudent(Long studentId, StudentDto updateStudent) {
        Student student = studentRepository.findById(studentId).orElseThrow(()
                -> new ResourceNotFoundException("Student is not exist with given id: " + studentId));

        student.setFirstName(updateStudent.getFirstName());
        student.setLastName(updateStudent.getLastName());
        student.setEmail(updateStudent.getEmail());

        Student updatedStudent = studentRepository.save(student);
        return StudentMapper.mapToStudentDto(updatedStudent);
    }

    @Override
    public void deleteStudent(Long studentId) {
        Student student = studentRepository.findById(studentId).orElseThrow(()
                -> new ResourceNotFoundException("Student is not exist with given id: " + studentId));

        studentRepository.deleteById(studentId);

    }


}
