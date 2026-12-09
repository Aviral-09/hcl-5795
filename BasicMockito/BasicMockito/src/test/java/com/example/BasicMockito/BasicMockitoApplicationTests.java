package com.example.BasicMockito;

import com.example.BasicMockito.entity.Student;
import com.example.BasicMockito.repository.StudentRepository;
import com.example.BasicMockito.service.StudentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

	@Mock
	private StudentRepository repo;

	@InjectMocks
	private StudentService service;

	@Test
	void testGetStudentName() {
		Student s = new Student(1L, "Aviral");
		when(repo.findById(1L)).thenReturn(s);

		String name = service.getStudentName(1L);

		assertEquals("Aviral", name);
		verify(repo).findById(1L);
	}
}