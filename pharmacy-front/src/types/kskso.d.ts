type PostcodeData = {
  address: string
}

type PostcodeData = {
  oncomplete: (data: PostcodeData) => void
}

declare const kakao: {
  Postcode: new (options: PostcodeData)
}