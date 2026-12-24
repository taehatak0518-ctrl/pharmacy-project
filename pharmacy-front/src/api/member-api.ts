// axiox객체생성
// 백엔드랑 연결 통로 개통
import { api } from '@/api/api'
import type { Member } from '@/types/member'

// 멤버 목록 전체 가져오기
// GET - /api/members
export const fetchMembers = async () => {
  const Response = await api.get<Member[]>('/members')
  return Response.data
}
//멤버 추가하기
// POST - /api/members
// 추가: POST /api/members (두 번째 값이 JSON 바디가 된다)
export const createMember = async (name: string, email: string) => {
  await api.post('/members', { name: name, email: email })
}

// 삭제: DELETE /api/members/1
export const deleteMember = async (id: number) => {
  await api.delete(`/members/${id}`)
}
