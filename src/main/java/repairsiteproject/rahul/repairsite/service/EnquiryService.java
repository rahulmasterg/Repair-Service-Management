package repairsiteproject.rahul.repairsite.service;

import repairsiteproject.rahul.repairsite.model.Enquiry;

import java.util.List;

public interface EnquiryService {

    Enquiry createEnquiry(Enquiry enquiry);

    List<Enquiry> getAllEnquiries();

    Enquiry getEnquiryById(Long id);

    void deleteEnquiry(Long id);
}