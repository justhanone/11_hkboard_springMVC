package com.hk.board.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hk.board.daos.IHkDao;
import com.hk.board.dtos.HkDto;

//Controller <---> Service <---> Dao(repository)
@Service
public class HkServiceImp implements IHkService {
	
	@Autowired
	private IHkDao hkDao;
	
	@Override
	public List<HkDto> getAllList() {
		return hkDao.getAllList();
	}

	@Override
	public boolean insertBoard(HkDto dto) {
		// TODO Auto-generated method stub
		return hkDao.insertBoard(dto);
	}

	@Override
	public HkDto getBoard(int seq) {
		// TODO Auto-generated method stub
		return hkDao.getBoard(seq);
	}

	@Override
	public boolean updateBoard(HkDto dto) {
		// TODO Auto-generated method stub
		return hkDao.updateBoard(dto);
	}

	@Override
	public boolean deleteBoard(int seq) {
		// TODO Auto-generated method stub
		return hkDao.deleteBoard(seq);
	}

	@Override
	public boolean mulDel(String[] seqs) {
		// TODO Auto-generated method stub
		return hkDao.mulDel(seqs);
	}
	
}
