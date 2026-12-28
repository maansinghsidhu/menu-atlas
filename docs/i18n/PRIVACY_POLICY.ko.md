# 개인정보 처리방침 — MenuAtlas

**시행일:** 2026년 12월 27일  
**개발자:** Northfield Software LTD (마니 싱 / Maani Singh)  
**주소:** 89 Queens Head Road, Birmingham, UK  
**연락처:** maanindersinghsidhu@gmail.com  
**온라인 URL:** https://maansinghsidhu.github.io/northfield-software-ltd/privacy-policy.html#menu-atlas

## 1. 오프라인 우선 및 최소한의 데이터 수집
MenuAtlas는 식품 알레르기 안전을 위해 100% 오프라인으로 작동하도록 설계되었습니다. 알레르겐 프로필, 스캔한 요리 분석 내용, 저장된 식당 저널은 Android Room 및 DataStore를 사용하여 기기에 로컬로 저장됩니다.

- **광고 및 분석 트래커 없음:** MenuAtlas에는 서드파티 광고 SDK나 행동 트래커가 전혀 포함되어 있지 않습니다.
- **계정 강제 없음:** 오프라인 셰프 카드나 오프라인 메뉴 스캔을 사용하기 위해 계정을 만들거나 로그인할 필요가 없습니다.

## 2. 카메라 및 기기 내 OCR
`CAMERA` 권한을 부여하면 MenuAtlas는 CameraX와 기기 내 ML Kit 텍스트 인식 기능을 사용하여 레스토랑 메뉴에서 텍스트를 추출합니다. 카메라 프레임은 메모리에서 처리되며 오프라인 스캔 중에 외부 서버로 전송되거나 저장되지 않습니다.

## 3. 선택적 Pro 기능 (Gemini AI 및 클라우드 동기화)
- **Gemini 2.5 Flash 메뉴 해독기 (Pro):** *Gemini 2.5 Flash로 해독*을 명시적으로 탭한 경우에만 선택한 메뉴 사진 또는 텍스트가 TLS를 통해 안전하게 Google Firebase AI Logic으로 전송되어 요리 설명과 알레르겐 경고를 반환합니다.
- **선택적 클라우드 동기화:** 설정에서 Google Credential Manager로 명시적으로 로그인한 경우에만 알레르겐 프로필, 최근 스캔 및 요리 저널이 비공개로 격리된 Cloud Firestore 계정(`users/{uid}/records/...`)에 동기화됩니다. 언제든지 로그아웃하거나 동기화된 데이터를 삭제할 수 있습니다.
- **Google Play Billing:** 구독 및 평생 이용권은 Google Play에서 직접 처리합니다. Northfield Software LTD는 사용자의 결제 카드 정보를 수신하거나 저장하지 않습니다.

## 4. 데이터 내보내기 및 삭제
정리된 CSV 백업을 통해 프로필을 내보내거나 가져오거나 앱에서 직접 저널 항목을 삭제할 수 있습니다. 선택적 클라우드 동기화 레코드 삭제를 요청하려면 `maanindersinghsidhu@gmail.com`으로 문의하세요.

## 5. 의료 면책 조항
MenuAtlas는 의사소통 및 메뉴 해독 보조 도구입니다. 중증 또는 생명을 위협하는 알레르기가 있는 경우 외식하기 전에 항상 레스토랑 주방 직원에게 성분을 직접 확인하세요.
