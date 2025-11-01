package org.example.software_lab_5.service;


import org.example.software_lab_5.entity.ApplicationRequest;
import org.example.software_lab_5.entity.Courses;
import org.example.software_lab_5.entity.Operator;
import org.example.software_lab_5.repository.ApplicationRequestRepository;
import org.example.software_lab_5.repository.CoursesRepository;
import org.example.software_lab_5.repository.OperatorRepository;
    import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ApplicationRequestService {

    private final ApplicationRequestRepository requestRepository;
    private final CoursesRepository courseRepository;
    private final OperatorRepository operatorRepository;

    public ApplicationRequestService(ApplicationRequestRepository requestRepository,
                                     CoursesRepository courseRepository,
                                     OperatorRepository operatorRepository) {
        this.requestRepository = requestRepository;
        this.courseRepository = courseRepository;
        this.operatorRepository = operatorRepository;
    }

    public List<ApplicationRequest> findAll() {
        return requestRepository.findAll();
    }

    public List<ApplicationRequest> findPending() {
        List<ApplicationRequest> pending = requestRepository.findByHandled(false);
        pending.forEach(r -> System.out.println(" - " + r.getUserName() + " handled=" + r.isHandled()));
        return pending;
    }

    public List<ApplicationRequest> findProcessed() {
        List<ApplicationRequest> processed = requestRepository.findByHandled(true);
        processed.forEach(r -> System.out.println(" - " + r.getUserName() + " handled=" + r.isHandled()));
        return processed;
    }

    public Optional<ApplicationRequest> findById(Long id) {
        return requestRepository.findById(id);
    }

    public ApplicationRequest save(ApplicationRequest request) {
        return requestRepository.save(request);
    }

    public void deleteById(Long id) {
        requestRepository.deleteById(id);
    }

    public List<Courses> getAllCourses() {
        return courseRepository.findAll();
    }

    public List<Operator> getAllOperators() {
        return operatorRepository.findAll();
    }

    public void assignOperatorsToRequest(Long requestId, List<Long> operatorIds) {
        ApplicationRequest request = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        List<Operator> operators = operatorRepository.findAllById(operatorIds);

        request.getOperators().addAll(operators);
        request.setHandled(true);

        requestRepository.save(request);
    }


}
