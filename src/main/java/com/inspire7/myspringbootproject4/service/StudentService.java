package com.inspire7.myspringbootproject4.service;

import com.inspire7.myspringbootproject4.controller.dto.StudentDTO;
import com.inspire7.myspringbootproject4.entity.Student;
import com.inspire7.myspringbootproject4.exception.BusinessException;
import com.inspire7.myspringbootproject4.exception.ErrorCode;
import com.inspire7.myspringbootproject4.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Stream;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    @Transactional
    public StudentDTO.Response createStudent(StudentDTO.Request request){
        //학번이 중복되면 Exception 발생
        if(studentRepository.existsByStudentNumber(request.getStudentNumber())){
            throw new BusinessException(ErrorCode.STUDENT_NUMBER_DUPLICATE, request.getStudentNumber());
        }
        //Request DTO => Entity로 변환
        Student student = Student.builder()
                .name(request.getName())
                .studentNumber(request.getStudentNumber())
                .build();
        Student savedStudent = studentRepository.save(student);
        //Entity => Response DTO 변환
        return StudentDTO.Response.fromEntity(savedStudent);
    }

    //Id로 1명의 학생조회
    public StudentDTO.Response getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Student", "id", id));
        return StudentDTO.Response.fromEntity(student);
    }

    //StudentNumber(학번)으로 1명의 학생조회
    public StudentDTO.Response getStudentByStudentNumber(String studentNumber) {
        Student student = studentRepository.findByStudentNumber(studentNumber)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Student", "Student Number", studentNumber));
        return StudentDTO.Response.fromEntity(student);
    }

    public List<StudentDTO.Response> getAlltStjudentsV1() {
        List<Student> studentList = studentRepository.findAll();

        Stream<Student> stream = studentList.stream();

        Stream<StudentDTO.Response> responseStream = stream.map(entity -> StudentDTO.Response.fromEntity(entity));

        List<StudentDTO.Response> list = responseStream.toList();

        return list;
    }

    public List<StudentDTO.Response> getAlltStjudentsV2() {

        return studentRepository.findAll()
                .stream()
                .map(studentEntity ->StudentDTO.Response.fromEntity(studentEntity))
                .toList();
    }

    //Student 수정
    @Transactional
    public StudentDTO.Response updateStudent(Long id, StudentDTO.Request request) {
        // Find the student
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Student", "id", id));

        // 저장된 학번(student.getStudentNumber())과 요청한 학번(request.getStudentNumber())이 일치하지 않으면
        if (!student.getStudentNumber().equals(request.getStudentNumber()) &&
                //요청한 학번이 중복되는지 체크하기 위해서 해당학번으로 Student 조회
                studentRepository.existsByStudentNumber(request.getStudentNumber())) {
            throw new BusinessException(ErrorCode.STUDENT_NUMBER_DUPLICATE,
                    request.getStudentNumber());
        }

        // Update student basic info
        student.setName(request.getName());
        student.setStudentNumber(request.getStudentNumber());

        // Save and return updated student
//        Student updatedStudent = studentRepository.save(student);
//        return StudentDTO.Response.fromEntity(updatedStudent);
        return StudentDTO.Response.fromEntity(student);
    }

    @Transactional
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                    "Student", "id", id);
        }
        studentRepository.deleteById(id);
    }
}
