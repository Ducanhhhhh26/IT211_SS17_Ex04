package springboot.ex04.compare;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ComparisonReportService {

    public List<ComparisonItem> buildComparison() {
        ComparisonItem sessionBased = new ComparisonItem(
            "Session-based Authentication",
            List.of(
                "Trien khai don gian voi ung dung web truyen thong, de kiem soat dang nhap/dao xuat.",
                "Co the vo hieu phien ngay lap tuc o server, giam rui ro token bi lo con hieu luc."
            ),
            List.of(
                "Kho mo rong ngang khi co hang trieu user, can sticky session hoac he thong session store tap trung.",
                "Khong toi uu cho API mobile va giao tiep microservices vi phu thuoc trang thai phien tren server."
            )
        );

        ComparisonItem jwt = new ComparisonItem(
            "JWT Authentication",
            List.of(
                "Stateless, de scale theo chieu ngang va phu hop kien truc phan tan/microservices.",
                "Phu hop web va mobile qua header Authorization, giam phu thuoc cookie/session server."
            ),
            List.of(
                "Kho thu hoi ngay lap tuc neu khong co blacklist/short-lived token + refresh token.",
                "Tang do phuc tap van hanh: quan ly secret/key rotation, thoi gian het han, xu ly token leak."
            )
        );

        return List.of(sessionBased, jwt);
    }

    public Map<String, Object> buildRecommendation() {
        String report = """
            Trong boi canh Blockchain Explorer phuc vu quy mo lon, yeu cau ho tro dong thoi web, mobile va cac dich vu phan tan,
            JWT la lua chon phu hop hon Session-based Authentication cho tang xac thuc chinh. Voi Session-based,
            he thong de bat dau khi chi co mot web app don khoi, va uu diem lon la co the huy phien ngay tren server.
            Tuy nhien, khi so luong nguoi dung tang manh theo dia ly, viec luu trang thai session tren server tro thanh diem nghẽn:
            can sticky session, can bo nho lon, hoac can bo session store chia se, lam tang do phuc tap van hanh va chi phi.

            Nguoc lai, JWT cho phep xac thuc stateless, moi request tu mang kem token nen backend co the scale out de dang
            qua load balancer ma khong phu thuoc trang thai phien. Dieu nay rat hop voi API-first design va kien truc microservices,
            noi cac service can xac minh danh tinh nhanh ma khong goi nguoc lai session trung tam. JWT cung tu nhien ho tro da thiet bi
            (web/mobile) qua Authorization header, giam phu thuoc cookie trong cac tinh huong cross-domain.

            Doi lai, JWT khong phai "mien phi" ve bao mat: can token ngan han, refresh token an toan, co che revoke/blacklist cho tinh huong
            dang xuat bat buoc, va quy trinh xoay secret dinh ky. Vi vay, de xuat toi uu la dung JWT cho he thong san xuat de dat scalability
            va kha nang tich hop microservices; dong thoi giu Session cho cac khu vuc noi bo don gian (neu can) hoac de minh hoa/hoc tap.
            Ket hop them cac bien phap bao mat nhu HTTPS bat buoc, luu token an toan, gioi han toc do dang nhap, va audit log,
            he thong se dat can bang tot giua hieu nang, kha nang mo rong va an toan van hanh.
            """;

        return Map.of(
            "recommendedApproach", "JWT-first for production APIs, Session for simple internal web flows",
            "analysis", report.strip()
        );
    }
}

