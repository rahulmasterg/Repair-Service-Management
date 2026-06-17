package repairsiteproject.rahul.repairsite.service.impl;

import repairsiteproject.rahul.repairsite.model.Enquiry;
import repairsiteproject.rahul.repairsite.repository.EnquiryRepository;
import repairsiteproject.rahul.repairsite.service.EnquiryService;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnquiryServiceImpl implements EnquiryService {

    private final EnquiryRepository enquiryRepository;

    public EnquiryServiceImpl(EnquiryRepository enquiryRepository) {
        this.enquiryRepository = enquiryRepository;
    }

    @Override
    public Enquiry createEnquiry(Enquiry enquiry) {
        return enquiryRepository.save(enquiry);
    }

    @Override
    public List<Enquiry> getAllEnquiries() {
        return enquiryRepository.findAll();
    }

    @Override
    public Enquiry getEnquiryById(Long id) {
        return enquiryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enquiry not found"));
    }

    @Override
    public void deleteEnquiry(Long id) {
        Enquiry enquiry = getEnquiryById(id);
        enquiryRepository.delete(enquiry);
    }
}