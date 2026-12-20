# AI review: PR #1 (multiply, divide)

Review-д өгсөн input: `git diff main...feature/multiply-divide -- src`
Шалгасан хүрээ: review-checklist.md-ийн 6 чиглэл.

| # | Олдвор | Checklist-ийн чиглэл | Мөр | Миний шийдвэр |
|---|--------|----------------------|-----|---------------|
| 1 | `divide(Integer.MIN_VALUE, -1)` int overflow болж `MIN_VALUE` буцаана. Хязгаарын тохиолдол, тест байхгүй. | 1. Зөв байдал | Calculator.java `return a / b;` | Зөвшөөрсөн: `divideMinValueByMinusOne` тест нэмсэн. |
| 2 | `multiply` overflow-г анхаарахгүй (`Integer.MAX_VALUE * 2`). | 1. Зөв байдал | Calculator.java `return a * b;` | Няцаасан: даалгавар overflow-ийн шаардлага заагаагүй, `multiplyExact` нь зан үйлийг өөрчилнө. |
| 3 | `divide(7, -2)` (сөрөг хуваагч) тест байхгүй. | 2. Тестүүд | CalculatorTest.java | Зөвшөөрсөн: `divideNegativeDivisor` тест нэмсэн. |
| 4 | `assertThrows` нь exception-ий message-ийг шалгадаггүй. | 2. Тестүүд | CalculatorTest.java `divideByZeroThrows` | Няцаасан: message шалгах нь implementation-ийн нарийн зүйлд хэт уяагдана, exception-ий төрөл шаардлагад хангалттай. |
| 5 | `multiply`, `divide`-ийн Javadoc-т `@param`, `@return` байхгүй. | 3. Уншигдах байдал | Calculator.java Javadoc | Зөвшөөрсөн, жижиг засвар (хүсвэл нэмнэ). |
| 6 | Гаднаас ирсэн утга шалгалгүй ашигласан газар, нууц мэдээлэл, дотоод бүтэц задруулсан алдаа олдсонгүй. | 4. Аюулгүй байдал | - | Асуудал байхгүй. |
| 7 | Шаардлагагүй public гишүүн нэмэгдээгүй, өөрчлөлт зөв класст орсон. | 5. Дизайн | - | Асуудал байхгүй. |
| 8 | PR жижиг (~80 мөр), тайлбар 3 хэсэгтэй, CI ногоон. Харин results/ файлууд кодын өөрчлөлттэй хамт орсон. | 6. Процесс | PR-ын тайлбар | Зөвшөөрсөн: даалгавраар results/-г PR #1-д оруулах ёстой тул зориуд хийсэн. |
