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
	
	//글 추가 폼 이동
	@RequestMapping(value="/insertboardform.do", method=RequestMethod.GET)
	public String insertBoardForm() {
		return "insertboardform";
	}
	
	//글 추가 후 boardlist로 이동
	@RequestMapping(value="/insertboard.do", method=RequestMethod.POST)
	public String insertBoard(HkDto dto) {
							//파라미터 id,title,content -> HkDto가 받아줌
		boolean isS=hkService.insertBoard(dto);
		
		if(isS) {
			return "redirect:boardlist.do";
		}
		
		else {
			return "redirect:error.jsp";			
		}
	}
	
	//상세보기
	@RequestMapping(value="/boarddetail.do", method=RequestMethod.GET)
	public String boardDetail(Model model, int seq) {
		HkDto dto = hkService.getBoard(seq);
		model.addAttribute("dto", dto);
		
		return "boarddetail";
	}
	
	//글 삭제하기
	@RequestMapping(value="/muldel.do", method= {RequestMethod.GET, RequestMethod.POST} )
	public String mulDel(String[] seq) {
		boolean isS=hkService.mulDel(seq);
		
		if(isS) {
			return "redirect:boardlist.do";
		}
		
		else {
			return "redirect:error.jsp";
		}
	}
	
	//수정 폼 이동
	@RequestMapping(value="/boardupdateform.do", method=RequestMethod.GET)
	public String boardUpdateForm(Model model, int seq) {
		HkDto dto = hkService.getBoard(seq);
		model.addAttribute("dto", dto);
		
		return "boardupdateform";
	}
	
	//글 수정 후 boarddetail 이동
	@RequestMapping(value="/boardupdate.do", method=RequestMethod.POST)
	public String boardUpdate(HkDto dto) {
							//파라미터 seq,title,content -> HkDto가 받아줌
		boolean isS=hkService.updateBoard(dto);
								
		
		if(isS) {
			return "redirect:boarddetail.do?seq="+dto.getSeq();
		}
		
		else {
			return "redirect:error.jsp";
		}
	}
}
