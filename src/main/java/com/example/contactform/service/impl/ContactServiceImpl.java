package com.example.contactform.service.impl;

import com.example.contactform.dto.ContactDTO;
import com.example.contactform.entity.Contact;
import com.example.contactform.exception.DuplicateResourceException;
import com.example.contactform.exception.ResourceNotFoundException;
import com.example.contactform.repository.ContactRepository;
import com.example.contactform.service.ContactService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ContactServiceImpl implements ContactService {
    
    private final ContactRepository contactRepository;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    @Override
    @Transactional
    public ContactDTO createContact(ContactDTO contactDTO) {
        if (contactRepository.existsByEmail(contactDTO.getEmail())) {
            throw new DuplicateResourceException("Email already exists: " + contactDTO.getEmail());
        }
        
        Contact contact = mapToEntity(contactDTO);
        Contact savedContact = contactRepository.save(contact);
        return mapToDTO(savedContact);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ContactDTO> getAllContacts() {
        return contactRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public ContactDTO getContactById(Long id) {
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contact not found with id: " + id));
        return mapToDTO(contact);
    }
    
    @Override
    @Transactional
    public ContactDTO updateContact(Long id, ContactDTO contactDTO) {
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contact not found with id: " + id));
        
        if (!contact.getEmail().equals(contactDTO.getEmail()) && 
            contactRepository.existsByEmail(contactDTO.getEmail())) {
            throw new DuplicateResourceException("Email already exists: " + contactDTO.getEmail());
        }
        
        contact.setName(contactDTO.getName());
        contact.setMobileNumber(contactDTO.getMobileNumber());
        contact.setEmail(contactDTO.getEmail());
        contact.setCompanyName(contactDTO.getCompanyName());
        contact.setMessage(contactDTO.getMessage());
        
        Contact updatedContact = contactRepository.save(contact);
        return mapToDTO(updatedContact);
    }
    
    @Override
    @Transactional
    public void deleteContact(Long id) {
        if (!contactRepository.existsById(id)) {
            throw new ResourceNotFoundException("Contact not found with id: " + id);
        }
        contactRepository.deleteById(id);
    }
    
    private ContactDTO mapToDTO(Contact contact) {
        ContactDTO dto = new ContactDTO();
        dto.setId(contact.getId());
        dto.setName(contact.getName());
        dto.setMobileNumber(contact.getMobileNumber());
        dto.setEmail(contact.getEmail());
        dto.setCompanyName(contact.getCompanyName());
        dto.setMessage(contact.getMessage());
        dto.setCreatedAt(contact.getCreatedAt().format(FORMATTER));
        dto.setUpdatedAt(contact.getUpdatedAt().format(FORMATTER));
        return dto;
    }
    
    private Contact mapToEntity(ContactDTO dto) {
        Contact contact = new Contact();
        contact.setName(dto.getName());
        contact.setMobileNumber(dto.getMobileNumber());
        contact.setEmail(dto.getEmail());
        contact.setCompanyName(dto.getCompanyName());
        contact.setMessage(dto.getMessage());
        return contact;
    }
}