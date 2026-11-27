package com.example.food;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.util.List;

@SpringBootApplication
public class BackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(BackendApplication.class, args);
    }

    // Seed sample data only into an empty table, so restarts never duplicate it
    @Bean
    CommandLineRunner seed(FoodRepository repo) {
        return args -> {
            if (repo.count() > 0) return;
            repo.saveAll(List.of(
            new Food("Phở Bò", "/images/pho.jpg", "Nước dùng thanh ngọt, bánh phở mềm",
                List.of("500g bánh phở", "300g thịt bò thăn", "1kg xương bò", "1 củ hành tây", "Gừng, quế, hồi, thảo quả", "Hành lá, rau thơm", "Nước mắm, muối"),
                List.of("Chần xương bò qua nước sôi rồi rửa sạch.", "Nướng gừng, hành tây; rang quế, hồi, thảo quả.", "Ninh xương với gia vị 6–8 tiếng, hớt bọt thường xuyên.", "Nêm nước mắm, muối vừa ăn.", "Trụng bánh phở, xếp thịt bò thái mỏng lên trên.", "Chan nước dùng thật sôi, thêm hành và rau thơm.")),
            new Food("Bún Chả", "/images/bun-cha.jpg", "Chả nướng than hoa thơm lừng Hà Nội",
                List.of("500g thịt ba chỉ", "300g thịt nạc vai xay", "1kg bún tươi", "Nước mắm, đường, giấm", "Tỏi, ớt, đu đủ xanh", "Rau sống"),
                List.of("Ướp thịt với nước mắm, đường, hành tỏi 1 tiếng.", "Viên thịt xay thành chả viên.", "Nướng thịt và chả trên than hoa đến khi vàng.", "Pha nước chấm chua ngọt, thêm đu đủ ngâm.", "Dọn bún, rau sống cùng chả và nước chấm.")),
            new Food("Bánh Mì", "/images/banh-mi.jpg", "Vỏ giòn rụm, nhân đầy đặn",
                List.of("Bánh mì baguette", "Pate gan", "Chả lụa, thịt nguội", "Dưa góp cà rốt củ cải", "Dưa leo, ngò", "Ớt, xì dầu"),
                List.of("Nướng lại bánh mì cho giòn.", "Xẻ dọc bánh, phết pate.", "Xếp chả lụa, thịt nguội.", "Thêm dưa góp, dưa leo, ngò, ớt.", "Rưới chút xì dầu và thưởng thức.")),
            new Food("Gỏi Cuốn", "/images/goi-cuon.jpg", "Thanh mát, chấm tương đậu phộng",
                List.of("Bánh tráng", "200g tôm", "200g thịt ba chỉ luộc", "Bún tươi", "Xà lách, húng quế", "Tương đen, đậu phộng"),
                List.of("Luộc tôm và thịt, thái mỏng.", "Nhúng bánh tráng qua nước cho mềm.", "Xếp rau, bún, thịt, tôm lên bánh.", "Cuốn chặt tay.", "Pha tương đen với đậu phộng giã để chấm.")),
            new Food("Cơm Tấm", "/images/com-tam.jpg", "Sườn nướng mật ong đậm đà",
                List.of("Gạo tấm", "Sườn cốt lết", "Mật ong, sả, tỏi", "Trứng, thịt xay (chả trứng)", "Mỡ hành", "Nước mắm pha"),
                List.of("Ướp sườn với mật ong, sả, tỏi, nước mắm qua đêm.", "Nấu cơm tấm.", "Hấp chả trứng.", "Nướng sườn đến khi cháy cạnh.", "Dọn cơm với sườn, chả, mỡ hành và nước mắm.")),
            new Food("Bánh Xèo", "/images/banh-xeo.jpg", "Vỏ vàng giòn, nhân tôm thịt",
                List.of("Bột gạo", "Nước cốt dừa", "Bột nghệ", "Tôm, thịt ba chỉ", "Giá đỗ", "Rau sống, nước mắm chua ngọt"),
                List.of("Pha bột với nước cốt dừa, nghệ, hành lá.", "Xào sơ tôm và thịt.", "Đổ bột mỏng vào chảo nóng, thêm nhân và giá.", "Đậy nắp, chiên đến khi giòn rồi gập đôi.", "Cuốn với rau sống, chấm nước mắm.")),
            new Food("Bún Bò Huế", "/images/bun-bo-hue.jpg", "Cay nồng sả ớt, đậm vị mắm ruốc",
                List.of("1kg xương ống bò", "500g bắp bò", "Giò heo", "Chả cua, huyết", "Sả, mắm ruốc Huế", "Ớt sa tế, màu điều", "Bún sợi to"),
                List.of("Chần xương và giò heo, rửa sạch.", "Ninh xương với sả đập dập khoảng 3 tiếng.", "Luộc bắp bò và giò trong nồi nước dùng, vớt ra thái lát.", "Hòa mắm ruốc, lọc lấy nước trong cho vào nồi.", "Phi sả ớt với màu điều, cho vào nồi, nêm vừa ăn.", "Trụng bún, xếp bò, giò, chả, chan nước dùng.")),
            new Food("Chả Giò", "/images/cha-gio.jpg", "Vỏ giòn tan, nhân thịt nấm đầy ắp",
                List.of("Bánh tráng hoặc bánh đa nem", "300g thịt heo xay", "100g tôm băm", "Miến, nấm mèo", "Cà rốt, hành tây", "1 quả trứng", "Dầu ăn"),
                List.of("Ngâm miến, nấm mèo cho mềm rồi cắt nhỏ.", "Trộn thịt, tôm, miến, nấm, cà rốt, trứng; nêm gia vị.", "Cuốn nhân vào bánh tráng thật chặt.", "Chiên lửa vừa đến khi vàng giòn.", "Ăn kèm bún, rau sống và nước mắm chua ngọt.")),
            new Food("Bánh Cuốn", "/images/banh-cuon.jpg", "Bánh mỏng mềm, nhân thịt mộc nhĩ",
                List.of("300g bột gạo", "100g bột năng", "200g thịt heo xay", "Mộc nhĩ, hành tím", "Hành phi", "Chả lụa", "Nước mắm pha"),
                List.of("Pha bột gạo, bột năng với nước và chút muối, để 30 phút.", "Xào thịt với mộc nhĩ, hành tím làm nhân.", "Căng vải trên nồi nước sôi, tráng một lớp bột mỏng, đậy nắp 1 phút.", "Gỡ bánh, cho nhân vào và cuộn lại.", "Rắc hành phi, ăn với chả lụa và nước mắm.")),
            new Food("Mì Quảng", "/images/mi-quang.jpg", "Sợi mì vàng, ít nước đậm đà xứ Quảng",
                List.of("Mì Quảng sợi vàng", "300g tôm", "300g thịt ba chỉ", "Trứng cút", "Đậu phộng rang, bánh tráng mè", "Nghệ, hành tím, tỏi", "Rau sống"),
                List.of("Ướp tôm, thịt với nghệ, hành, tỏi, nước mắm.", "Xào thịt và tôm cho săn lại.", "Thêm nước vừa đủ ngập, cho trứng cút vào, nấu 20 phút.", "Trụng mì, xếp rau sống dưới đáy tô.", "Cho mì, thịt, tôm và một ít nước dùng sệt lên trên.", "Rắc đậu phộng, ăn kèm bánh tráng mè.")),
            new Food("Cao Lầu", "/images/cao-lau.jpg", "Đặc sản phố cổ Hội An",
                List.of("Sợi cao lầu", "400g thịt heo nạc vai", "Ngũ vị hương, xì dầu", "Tỏi, hành tím, đường", "Tóp mỡ", "Rau thơm, giá"),
                List.of("Ướp thịt với ngũ vị hương, xì dầu, tỏi, đường qua đêm.", "Xíu thịt đến khi sệt lại, thái mỏng; giữ lại nước sốt.", "Trụng sợi cao lầu và giá.", "Xếp rau, sợi, thịt vào tô.", "Rưới nước sốt, rắc tóp mỡ giòn.")),
            new Food("Bún Riêu", "/images/bun-rieu.jpg", "Riêu cua chua thanh vị cà chua",
                List.of("500g cua đồng xay", "4 quả cà chua", "Đậu phụ chiên", "Mắm tôm", "Giấm bỗng hoặc me", "Hành lá, rau sống", "Bún tươi"),
                List.of("Lọc cua xay với nước, lấy nước cua.", "Đun nước cua lửa nhỏ, khuấy nhẹ cho gạch cua đóng thành mảng.", "Phi hành, xào cà chua rồi cho vào nồi.", "Thêm đậu phụ, nêm giấm bỗng và nước mắm.", "Trụng bún, chan nước riêu, ăn kèm mắm tôm, rau sống."))
            ));
        };
    }
}
