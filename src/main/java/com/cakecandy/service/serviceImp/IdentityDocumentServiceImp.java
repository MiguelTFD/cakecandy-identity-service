package com.cakecandy.service.serviceImp;

import com.cakecandy.dto.identitydocument.IdentityDocumentRequestDTO;
import com.cakecandy.dto.identitydocument.IdentityDocumentResponseDTO;
import com.cakecandy.entity.IdentityDocument;
import com.cakecandy.entity.User;
import com.cakecandy.mapper.identitydocument.IdentityDocumentMapper;
import com.cakecandy.repository.IdentityDocumentRepository;
import com.cakecandy.repository.UserRepository;
import com.cakecandy.service.IdentityDocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class IdentityDocumentServiceImp implements IdentityDocumentService {
  private final IdentityDocumentRepository identityDocumentRepository;
  private final IdentityDocumentMapper identityDocumentMapper;
  private final UserRepository userRepository;

  @Override
  public List<IdentityDocumentResponseDTO> listIdentityDocuments() {
    return identityDocumentRepository.findAll()
        .stream()
        .map(identityDocumentMapper::toDto)
        .toList();
  }

  @Override
  public IdentityDocumentResponseDTO getIdentityDocumentById(Long id) {
    return identityDocumentMapper.toDto(identityDocumentRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Identity document not found by ID : " + id)));
  }

  @Override
  public IdentityDocumentResponseDTO saveIdentityDocument(IdentityDocumentRequestDTO requestDTO) {
    User user = userRepository.findById(requestDTO.getUserId())
        .orElseThrow(() -> new RuntimeException("User not found by ID : " + requestDTO.getUserId()));
    IdentityDocument identityDocument = identityDocumentMapper.toEntity(requestDTO, user);
    IdentityDocument savedIdentityDocument = identityDocumentRepository.save(identityDocument);

    return identityDocumentMapper.toDto(savedIdentityDocument);
  }

  @Override
  public IdentityDocumentResponseDTO updateIdentityDocumentById(Long id, IdentityDocumentRequestDTO requestDTO) {
    IdentityDocument identityDocument = identityDocumentRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Identity document not found by ID : " + id));
    User user = userRepository.findById(requestDTO.getUserId())
        .orElseThrow(() -> new RuntimeException("User not found by ID : " + id));

    identityDocument.setIdentityDocumentNumber(requestDTO.getIdentityDocumentNumber());
    identityDocument.setIdentityDocumentType(requestDTO.getIdentityDocumentType());
    identityDocument.setUser(user);
    IdentityDocument updatedIdentityDocument = identityDocumentRepository.save(identityDocument);

    return identityDocumentMapper.toDto(updatedIdentityDocument);
  }

  @Override
  public void deleteIdentityDocumentById(Long id) {
    if (!identityDocumentRepository.existsById(id))
      throw new RuntimeException("Identity document not found by ID : " + id);
    identityDocumentRepository.deleteById(id);
  }
}
