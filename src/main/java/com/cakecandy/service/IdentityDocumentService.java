package com.cakecandy.service;

import com.cakecandy.dto.identitydocument.IdentityDocumentRequestDTO;
import com.cakecandy.dto.identitydocument.IdentityDocumentResponseDTO;

import java.util.List;

public interface IdentityDocumentService {
  List<IdentityDocumentResponseDTO> listIdentityDocuments();
  IdentityDocumentResponseDTO getIdentityDocumentById(Long id);
  IdentityDocumentResponseDTO saveIdentityDocument(IdentityDocumentRequestDTO requestDTO);
  IdentityDocumentResponseDTO updateIdentityDocumentById(Long id, IdentityDocumentRequestDTO requestDTO);
  void deleteIdentityDocumentById(Long id);
}
