import { api } from '@/api/api'
import type { Pharmacy } from '@/types/pharmacy'

// 멤버 목록 전체 가져오기
// GET - /api/members
export const fetchPharmacies = async (address: string) => {
  const response = await api.get<Pharmacy[]>('/pharmacies', {
    params: { address: address },
  })
  return response.data
}
