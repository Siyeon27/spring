package kr.co.sist.day0203;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController //요청시 응답 데이터를 그대로 응답(JSONObject)
public class MemberRestController {
	//아이디를 키로 사용하고, 사용자의 정보를 가진 MemberDTO를 값으로 저장
	private Map<String, MemberDTO> memberMap = new HashMap<String, MemberDTO>();
	
	@PostMapping("/members")
	public MessageDTO addMember(@RequestBody MemberDTO mDTO) {
		MessageDTO msgDTO = new MessageDTO("추가실패 - 아이디가 이미 존재합니다", false);
		String id = mDTO.getId();
		
		if(!memberMap.containsKey(id)) {
			memberMap.put(id, mDTO);
			msgDTO.setMsg("추가 성공");
			msgDTO.setFlag(true);
		}//end if
		
		System.out.println(memberMap);
		
		return msgDTO;
	}//addMember
	
	@GetMapping("/members")
	public Collection<MemberDTO> searchAllMember(){
		Collection<MemberDTO> collection = memberMap.values();
		
		System.out.println(collection);
		
		return collection;
	}
	
	@GetMapping("/members/{id}")
	public MemberDTO searchOneMember(@PathVariable String id) {
		MemberDTO mDTO = memberMap.get(id);
		
		return mDTO;
	}
	
	@PutMapping("/members/{id}")
	public MessageDTO modifyMember(@PathVariable String id, @RequestBody MemberDTO mDTO) {
		MessageDTO msgDTO = new MessageDTO("변경실패 - 아이디가 존재하지않습니다", false);
		
		if(memberMap.containsKey(id)) {
			mDTO.setId(id);
			
			memberMap.put(id, mDTO);
			msgDTO.setMsg("변경 성공");
			msgDTO.setFlag(true);
		}
		
		return msgDTO;
	}
	
	@DeleteMapping("/members/{id}")
	public MessageDTO removeMember(@PathVariable String id) {
		MessageDTO msgDTO = new MessageDTO("삭제 실패 - 아이디가 존재하지않습니다", false);
		
		if(memberMap.containsKey(id)) {
			memberMap.remove(id);
			msgDTO.setMsg("삭제 성공");
			msgDTO.setFlag(true);
		}
		
		return msgDTO;
	}
	
}//class
