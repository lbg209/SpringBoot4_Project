package com.inspire7.myspringbootproject4.repository;

public interface DepartmentSummary {

    Long getId();

    String getName();

    String getCode();

    /** 해당 학과에 속한 학생 수 */
    Long getStudentCount();
}
