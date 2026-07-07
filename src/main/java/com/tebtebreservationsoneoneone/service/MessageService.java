package com.tebtebreservationsoneoneone.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.tebtebreservationsoneoneone.domain.Message;
import com.tebtebreservationsoneoneone.dto.MessageDTO;
import com.tebtebreservationsoneoneone.dto.MessageSearchDTO;
import com.tebtebreservationsoneoneone.dto.MessagePageDTO;
import com.tebtebreservationsoneoneone.dto.MessageConvertCriteriaDTO;
import com.tebtebreservationsoneoneone.service.GenericService;
import com.tebtebreservationsoneoneone.dto.common.RequestDTO;
import com.tebtebreservationsoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface MessageService extends GenericService<Message, Integer> {

	List<Message> findAll();

	ResultDTO addMessage(MessageDTO messageDTO, RequestDTO requestDTO);

	ResultDTO updateMessage(MessageDTO messageDTO, RequestDTO requestDTO);

    Page<Message> getAllMessages(Pageable pageable);

    Page<Message> getAllMessages(Specification<Message> spec, Pageable pageable);

	ResponseEntity<MessagePageDTO> getMessages(MessageSearchDTO messageSearchDTO);
	
	List<MessageDTO> convertMessagesToMessageDTOs(List<Message> messages, MessageConvertCriteriaDTO convertCriteria);

	MessageDTO getMessageDTOById(Integer messageId);



	
}
