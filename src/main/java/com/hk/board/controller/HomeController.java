package com.hk.board.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.hk.board.dtos.HkDto;
import com.hk.board.service.IHkService;

@Controller
//@RequestMapping("/board") --> 요청할 때 /board/boardlist.do 이렇게 불러줘야 함
public class HomeController {
	
	@Autowired
	private IHkService hkService;
	
//	@RequestMapping(value = "/home.do", method=RequestMethod.GET)
//	public String home() {
//		
//		return "boardlist"; //WEB-INF/views/home.jsp로 응답 : ViewResolver가 home이라는 page를 찾아줌
//	}
	
	@RequestMapping(value="/boardlist.do", method=RequestMethod.GET)
	public String boardList(HttpServletRequest request, Model model) {
		
		List<HkDto> list=hkService.getAllList();
//		request.setAttribute("list", list); 이거도 가능함\
		model.addAttribute("list",list); //spring 문법.
		
		//viewResolver 객체가 페이지를 찾아준다.
		return "boardlist"; //forward 기능으로 실행됨
	}
}
