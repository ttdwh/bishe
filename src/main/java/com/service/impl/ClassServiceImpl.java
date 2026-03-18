package com.service.impl;

import com.entity.Class;
import com.entity.StudentClass;
import com.entity.vo.ClassDetailVO;
import com.mapper.ClassMapper;
import com.service.ClassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassServiceImpl implements ClassService {
    
    @Autowired
    private ClassMapper classMapper;
    
    @Override
    public List<Class> getClassesByTeacherId(Integer teacherId) {
        return classMapper.getClassesByTeacherId(teacherId);
    }
    
    @Override
    public List<Class> getClassesByCourseId(Integer courseId) {
        return classMapper.getClassesByCourseId(courseId);
    }
    
    @Override
    public Class getClassById(Integer id) {
        return classMapper.getClassById(id);
    }
    
    @Override
    public boolean createClass(Class clazz) {
        return classMapper.insert(clazz) > 0;
    }
    
    @Override
    public boolean updateClass(Class clazz) {
        return classMapper.update(clazz) > 0;
    }
    
    @Override
    public boolean deleteClass(Integer id) {
        return classMapper.delete(id) > 0;
    }
    
    @Override
    public List<StudentClass> getStudentsByClassId(Integer classId) {
        return classMapper.getStudentsByClassId(classId);
    }
    
    @Override
    public boolean addStudentToClass(Integer studentId, Integer classId) {
        StudentClass studentClass = new StudentClass();
        studentClass.setStudentId(studentId);
        studentClass.setClassId(classId);
        return classMapper.addStudentToClass(studentClass) > 0;
    }
    
    @Override
    public boolean removeStudentFromClass(Integer studentId, Integer classId) {
        return classMapper.removeStudentFromClass(studentId, classId) > 0;
    }
    
    @Override
    public List<ClassDetailVO> getClassesByStudentId(Integer studentId) {
        return classMapper.getClassesByStudentId(studentId);
    }
    
    @Override
    public ClassDetailVO getClassDetail(Integer classId, Integer studentId) {
        return classMapper.getClassDetail(classId, studentId);
    }
}
