package com.inspire7.myspringbootproject4.controller.dto;

import com.inspire7.myspringbootproject4.entity.Student;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

public class StudentDTO {
    //요청(Request)데이터를 저장하는 Static Inner 클래스
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Request {
        @NotBlank(message = "Student name is required")
        @Size(max = 30, message = "Student name cannot exceed 30 characters")
        private String name;

        @NotBlank(message = "Student number is required")
        @Size(max = 20, message = "Student number cannot exceed 20 characters")
        private String studentNumber;

        @NotNull(message = "Department ID is required")
        private Long departmentId;

        @Valid
        private StudentDetailDTO detailRequest;
    }//StudentDTO.Request

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class StudentDetailDTO {

        @Size(max = 200, message = "Address cannot exceed 200 characters")
        private String address;

        @NotBlank(message = "Phone number is required")
        @Size(max = 20, message = "Phone number cannot exceed 20 characters")
        private String phoneNumber;

        @Email(message = "Email format is invalid")
        @Size(max = 100, message = "Email cannot exceed 100 characters")
        private String email;

        private LocalDate dateOfBirth;
    } //StudentDetailDTO
/*
    //응답(Response)데이터를 저장하는 Static Inner 클래스
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Long id;
        private String name;
        private String studentNumber;

        public static Response fromEntity(Student student) {
            return Response.builder() //StudentDTO.ResponseBuilder
                    .id(student.getId())
                    .name(student.getName())
                    .studentNumber(student.getStudentNumber())
                    .build(); //StudentDTO.Response
        }
    }//StudentDTO.Response
*/
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Long id;
        private String name;
        private String studentNumber;
        private DepartmentDTO.SimpleResponse department;
        private StudentDetailResponse detail;

    public static Response fromEntity(Student student) {
        //학과는 기본 정보만 담는다. 학과별 학생 수는 학과 조회 API 가 제공한다.
        DepartmentDTO.SimpleResponse departmentResponse = student.getDepartment() != null
                ? DepartmentDTO.SimpleResponse.fromEntity(student.getDepartment())
                : null;

        StudentDetailResponse detailResponse = student.getStudentDetail() != null
                ? StudentDetailResponse.builder()
                .id(student.getStudentDetail().getId())
                .address(student.getStudentDetail().getAddress())
                .phoneNumber(student.getStudentDetail().getPhoneNumber())
                .email(student.getStudentDetail().getEmail())
                .dateOfBirth(student.getStudentDetail().getDateOfBirth())
                .build()
                : null;

        return Response.builder()
                .id(student.getId())
                .name(student.getName())
                .studentNumber(student.getStudentNumber())
                .department(departmentResponse)
                .detail(detailResponse)
                .build();
    }
}


    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class SimpleResponse {
        private Long id;
        private String name;
        private String studentNumber;

        public static SimpleResponse fromEntity(Student student) {
            return SimpleResponse.builder()
                    .id(student.getId())
                    .name(student.getName())
                    .studentNumber(student.getStudentNumber())
                    .build();
        }
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class StudentDetailResponse {
        private Long id;
        private String address;
        private String phoneNumber;
        private String email;
        private LocalDate dateOfBirth;
    }//StduentDTO.StudentDetailResponse
}