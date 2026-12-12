package com.ziad.controllers;

import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.ziad.repositories.HistoryRepository;

@Controller
@RequestMapping("/admin/history")
public class HistoryController {
	@Autowired
	private HistoryRepository historyRepository;
	
	private final static String PAGE_HISTORY ="History/history";
	
	private final static String REDIRECT_HISTORY = "redirect:/admin/history";
	
	private final static String ATTRIBUTE_HISTORY_LIST ="histories";
	
	@GetMapping("")
	public ModelAndView getHistory(){
		ModelAndView model = new ModelAndView(PAGE_HISTORY);
		model.addObject(ATTRIBUTE_HISTORY_LIST,historyRepository.findAll());
		return model;
	}
	
	@GetMapping("/delete/{idHistory}")
	public ModelAndView deleteHistory(@PathVariable("idHistory")Long idHistory) throws EntityNotFoundException {
		historyRepository.deleteById(idHistory);
		return new ModelAndView(REDIRECT_HISTORY);
	}
	
	@GetMapping("/clear")
	public ModelAndView deleteHistory() {
		historyRepository.deleteAll();
		return new ModelAndView(REDIRECT_HISTORY);
	}
}
