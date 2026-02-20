package kr.co.sist.board;

import java.util.List;
import kr.co.sist.car.CarController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;

@RequestMapping("/board")
@Controller
public class BoardController {

    private final CarController carController;
	@Autowired
	private BoardService bs;

    BoardController(CarController carController) {
        this.carController = carController;
    }
	
	@GetMapping("/boardList")
	public String boardList(RangeDTO rDTO, Model model) {
		int totalCount = bs.totalCnt(rDTO); //총 게시물의 수
		int pageScale = bs.pageScale(); //한 화면에 보여줄 게시물의 수
		int totalPage = bs.totalPage(totalCount, pageScale); //총 페이지 수
		int currentPage = rDTO.getCurrentPage(); //현재 페이지
		int startNum = bs.startNum(currentPage, pageScale);//시작 번호
		int endNum = bs.endNum(startNum, pageScale);//끝 번호
		
		rDTO.setStartNum(startNum);
		rDTO.setEndNum(endNum);
		rDTO.setTotalPage(totalPage);
		rDTO.setUrl("board/boardList");
		
		
		
//		String pagination = bs.pagination(rDTO);//페이지네이션
		List<BoardDomain> boardList = bs.searchBoardList(rDTO);//게시글 내용
		String pagination = bs.pagination2(rDTO, "center");//페이지네이션
		
		//시작 번호를 끝 번호부터 처리
//		System.out.println(totalCount - (currentPage - 1) * pageScale);
		
		model.addAttribute("listNum", totalCount - (currentPage - 1) * pageScale);
		model.addAttribute("boardList", boardList);
		model.addAttribute("pagination", pagination);
		
//		System.out.println(boardList);
//		System.out.println(pagination);
		
		return "board/boardList";
	}//boardList
	
	@GetMapping("/writeFrm")
	public String writeForm(HttpServletRequest request, Model model) {
		model.addAttribute("ip", request.getRemoteAddr());
		
		return "board/writeFrm";
	}//writeForm
	
	@PostMapping("/boardWriteFormProcess")
	public String writeFormProcess(BoardDTO bDTO, HttpServletRequest request, Model model) {
		bDTO.setIp(request.getRemoteAddr());
		
		boolean flag = bs.addBoard(bDTO);
		String resultMsg = "작성 성공";
		
		if(!flag) {
			resultMsg = "작성 실패";
		}
		
		model.addAttribute("msg", resultMsg);
		model.addAttribute("flag", flag );
		
		return "board/boardWriteFormProcess";
	}//writeFormProcess
	
	@GetMapping("/boardDetail")
	public String boardDetail(@RequestParam(defaultValue = "0") int num, Model model) {
		BoardDomain boardDomain = bs.searchOneBoard(num);
		
		model.addAttribute("boardDomain", boardDomain);
		
		return "board/boardDetail";
	}//boardDetail
	
	@PostMapping("/modifyBoardProcess")
	public String modifyBoardProcess(BoardDTO bDTO, HttpServletRequest request, Model model) {
		bDTO.setIp(request.getRemoteAddr());
		
		boolean flag = bs.modifyBoard(bDTO);
		
		model.addAttribute("flag", flag);
		
		return "board/modifyBoardProcess";
	}//modifyBoardProcess
	
	@PostMapping("/removeBoardProcess")
	public String removeBoardProcess(BoardDTO bDTO, Model model) {
		boolean flag = bs.removeBoard(bDTO);
		
		model.addAttribute("flag", flag);
		
		return "board/removeBoardProcess";
	}//removeBoardProcess
}//class
