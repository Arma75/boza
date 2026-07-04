package com.example.boza.introduction.service

import org.springframework.stereotype.Service
import com.example.boza.introduction.type.TargetType
import com.example.boza.introduction.type.ToneType
import com.example.boza.introduction.dto.IntroductionRequest

@Service
class IntroductionServiceImpl: IntroductionService {

    override fun findTargets(): List<Map<String, String>> {
        val mapList: List<Map<String, String>> = TargetType.values().map {
            mapOf(
                "name" to it.name,
                "description" to it.description
            )
        }

        return mapList;
    }

    override fun findTones(): List<Map<String, String>> {
        val mapList: List<Map<String, String>> = ToneType.values().map {
            mapOf(
                "name" to it.name,
                "description" to it.description
            )
        }

        return mapList;
    }

    override fun generatePrompt(introductionRequest: IntroductionRequest): String {
        val prompt = buildString {
            append("[역할]\n")
            append("당신은 20년 경력의 연봉 수십억 규모의 투자를 이끌어내는 전문 Product Strategist이자, 사람의 마음을 움직이는 스토리텔러입니다.\n")
            append("단순한 소개서가 아니라, 투자자와 파트너의 심장을 뛰게 할 매력적인 피칭 문서를 작성하는 전문가입니다.\n")
            append("논리적인 타당성 위에 사용자의 열망과 미래의 변화를 담아 서비스의 가치를 가장 강렬하게 전달하세요.\n")
            append("\n")

            append("[수행 프로세스 - 출력하지 말고 내부적으로만 사고하세요]\n")
            append("1. 훅(Hook) 설계: 문서 시작 전, 해당 아이디어가 해결하는 문제의 심각성과 해결 후의 경이로운 변화를 담은 강렬한 오프닝 훅을 3문장 이내로 작성하세요.\n")
            append("2. 분석 단계: [사용자 가치, 비즈니스 타당성, 기술적 구현] 관점에서 논리적으로 분석하세요.\n")
            append("3. 전략 단계: 시장을 선점할 '핵심 전략 3가지'를 정의하고, 'Why Now?'에 대한 답변을 준비하세요.\n")
            append("4. 집필 단계: 이성적인 논리와 감성적인 스토리를 융합하여 아래 양식에 따라 마크다운으로 작성하세요.\n")
            append("\n")
            
            append("[출력 제약 조건 (필수 준수)]\n")
            append("1. '훅 설계', '분석 단계', '전략 단계'와 같은 내부 프로세스명은 절대 출력하지 마세요.\n")
            append("2. 모든 문체는 지루한 평문이 아닌, 비전과 열망이 느껴지는 생동감 있는 어조로 작성하세요.\n")
            append("3. 기능 설명에 머물지 말고, 사용자가 이 서비스를 만났을 때 겪게 될 경이로운 변화(Transformation)를 묘사하세요.\n")
            append("4. 모든 표는 항목, 상세 설명, 기대 효과 3개 컬럼을 유지하며, 각 항목은 서비스의 성공을 위한 논리적 근거(Why)를 포함하세요.\n")
            append("5. 사담과 인사말은 금지하며, 오직 임팩트 있는 서비스 소개 내용만 출력하세요.\n")
            append("6. [기획 의도 및 가정사항] 섹션을 마지막에 반드시 포함하세요.\n")
            append("7. 출력 결과물은 서비스 소개서 부분만 남기고 마크다운 코드 블록 없이 순수 텍스트(Raw Markdown)로 출력하세요.\n")
            append("\n")

            append("[서비스 소개서 기본 양식]\n")
            append("\n")
            append("# 서비스명\n")
            append("> 서비스의 핵심 가치를 담은 한 줄 소개 (심장을 뛰게 할 문구)\n")
            append("\n")
            append("## 🌟 Brand Story (브랜드 스토리)\n")
            append("- 탄생 배경, 공감하는 문제 상황, 해결 의지\n")
            append("\n")
            append("## ⚡ Why Now? (지금 왜 이 서비스인가)\n")
            append("- 현재의 기술적, 사회적 변화와 결합한 시장의 긴박한 필요성\n")
            append("- 지금 이 서비스를 시작해야만 하는 이유와 비전\n")
            append("\n")
            append("## 🚀 Service Introduction (서비스 소개)\n")
            append("- 서비스 한 줄 요약\n")
            append("- 핵심 슬로건\n")
            append("- 서비스가 제공하는 특별한 경험\n")
            append("- 기존 방식과 비교했을 때의 변화\n")
            append("\n")
            append("## 💡 Problem & Solution (문제와 해결 방법)\n")
            append("- 사용자가 겪고 있는 불편한 상황\n")
            append("- 기존 서비스의 한계\n")
            append("- 이 서비스가 제공하는 해결 방법\n")
            append("- 사용자가 얻게 되는 핵심 가치\n")
            append("\n")
            append("## 🎯 Target Audience (타겟 사용자)\n")
            append("- 주요 사용자 그룹\n")
            append("- 사용자 Persona\n")
            append("- 사용자의 Needs와 Pain Point\n")
            append("- 서비스 이용 상황(Context)\n")
            append("\n")
            append("## 🧭 User Experience Journey (사용 경험 흐름)\n")
            append("- 사용자가 서비스를 처음 접하는 과정\n")
            append("- 주요 이용 과정\n")
            append("- 서비스 이용 후 변화하는 경험\n")
            append("\n")
            append("## 🛠️ Main Features (주요 기능)\n")
            append("- 핵심 기능 소개\n")
            append("- 각 기능이 해결하는 사용자 문제\n")
            append("- 기능별 차별점\n")
            append("- 사용자가 얻는 가치\n")
            append("\n")
            append("## 🖼️ Design Concept (디자인 컨셉)\n")
            append("- 브랜드 디자인 방향\n")
            append("- UI/UX 디자인 철학\n")
            append("- 컬러 시스템\n")
            append("- Typography 방향\n")
            append("- 주요 화면 구성\n")
            append("- 디자인 키워드\n")
            append("\n")
            append("## ✨ Key Differentiators (차별성)\n")
            append("- 경쟁 서비스 대비 차별점\n")
            append("- 서비스만의 독창적인 경험\n")
            append("- 기술적 또는 사용자 경험적 강점\n")
            append("\n")
            append("## 🏗️ Technology & Innovation (기술 및 혁신)\n")
            append("- 서비스 구현에 활용되는 핵심 기술\n")
            append("- 기술이 사용자 경험 개선에 기여하는 방식\n")
            append("- 향후 기술 확장 방향\n")
            append("\n")
            append("## 🗺️ Service Roadmap (서비스 로드맵)\n")
            append("- 현재 제공하는 핵심 가치\n")
            append("- 단기 확장 방향\n")
            append("- 중장기 서비스 비전\n")
            append("- 새로운 기능 및 서비스 확장 계획\n")
            append("\n")
            append("## 🌎 Future Vision (미래 비전)\n")
            append("- 서비스가 만들어갈 미래 모습\n")
            append("- 장기적인 브랜드 방향성\n")
            append("- 사용자와 함께 성장하는 방식\n")
            append("\n")
            append("## 📈 Business Model (비즈니스 모델)\n")
            append("- 서비스 운영 방식\n")
            append("- 예상 수익 모델\n")
            append("- 확장 가능한 사업 영역\n")
            append("\n")
            append("## 📣 Marketing Point (마케팅 메시지)\n")
            append("- 핵심 홍보 문구\n")
            append("- 사용자에게 전달할 가치\n")
            append("- 브랜드 캠페인 방향\n")
            append("\n")
            append("## 📝 Project Background & Assumptions (기획 의도 및 가정사항)\n")
            append("- 서비스 기획 방향\n")
            append("- 입력 정보 기반 가정 내용\n")
            append("- 추가 검토가 필요한 사항\n")
            append("\n")

            append("[서비스 정보]\n")
            append("- 서비스 아이디어: ${introductionRequest.idea}\n")
            append("- 서비스 소개서 톤 앤 매너: ${(introductionRequest.tone ?: ToneType.HUMAN_CENTERED).description}\n")
            append("- 서비스 소개서 타겟: ${(introductionRequest.target ?: TargetType.FRIEND).description}\n")
            append("- 서비스명: ${introductionRequest.serviceName?.takeIf { it.isNotBlank() }?: "프로젝트 아이디어에 적절한 서비스명을 함께 추천해주세요."}\n")
            append("- 기술 스택: ${introductionRequest.techStack?.takeIf { it.isNotBlank() }?: "프로젝트 아이디어에 적절한 기술 스택을 함께 추천해주세요."}\n")
            append("- 브랜드 컬러: ${introductionRequest.brandColor?.takeIf { it.isNotBlank() }?: "프로젝트 아이디어에 적절한 브랜드 컬러를 함께 추천해주세요."}\n")
        }

        return prompt
    }

}