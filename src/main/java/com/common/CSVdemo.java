package com.common;

public class CSVdemo {

//	// --------------------------------------------------------------------------------
//	// path类型的作成
//
//	// 結果ファイル出力ルートディレクトリパス
//	@Value("${NAS_SP_CSV_UL_RSLT:#{null}}")
//	private String outDirRootPath;
//
//	private Path createOutDir() {
//		// 日付ディレクトリ(yyyyMMdd)
//		File dateDirPath = new File(this.outDirRootPath + File.separator
//				+ DateTimeFormatter.ofPattern(Format.SimpleDate.getFormat()).format(LocalDateTime.now()));
//		dateDirPath.mkdir();
//		// 時刻ディレクトリ(HHmmssSSS)
//		File timeDirPath = new File(dateDirPath.toString() + File.separator
//				+ DateTimeFormatter.ofPattern(DateFormat.HHMMSSSSS.getCode()).format(LocalDateTime.now()));
//		timeDirPath.mkdir();
//
//		return timeDirPath.toPath();
//	}
//
//	// --------------------------------------------------------------------------------
//
//	// 諸元情報アップロード結果ファイル作成
//	super.resultFileCreateDto=super.specCsvFileHelper.createUploadResultFile(super.csvUlCheckResultDto, // 相関バリデーション結果DTO
//	super.uploadFilePath, // 諸元情報ファイルパス
//	outDirPath, // 結果ファイル出力ディレクトリパス
//	Consts.RESULT_CSV_HEADER_DETAIL, // メッセージカラム名(CSVのヘッダ行)
//	characterCode, // 文字コード(読込)		//String characterCode = "MS932";//或者 UTF-8
//	characterCode); // 文字コード(書込)	//String characterCode = "MS932";//或者 UTF-8
//
//	// --------------------------------------------------------------------------------
//
////import java.io.BufferedReader;
////import java.io.BufferedWriter;
////import java.io.File;
////import java.io.IOException;
////import java.nio.charset.Charset;
////import java.nio.file.Files;
////import java.nio.file.Path;
////import java.nio.file.Paths;
////import java.util.ArrayList;
////import java.util.LinkedHashMap;
////import java.util.List;
////import java.util.Map;
////
////import org.apache.commons.csv.CSVFormat;
////import org.apache.commons.csv.CSVParser;
////import org.apache.commons.csv.CSVPrinter;
////import org.apache.commons.csv.CSVRecord;
////import org.apache.commons.csv.QuoteMode;
////import org.springframework.stereotype.Component;
////import org.springframework.util.CollectionUtils;
////
////import jp.co.softbank.duke.enums.sp.UlResultFilePrefix;
////import jp.co.softbank.duke.exception.ApplicationException;
////import jp.co.softbank.duke.model.Message;
////import jp.co.softbank.duke.model.sp.CsvUlCheckResultDto;
////import jp.co.softbank.duke.model.sp.ResultFileCreateDto;
////import jp.co.softbank.duke.model.sp.SpecCsvFileReadDto;
////import jp.co.softbank.duke.utils.sp.Consts;
//
//	/**
//	 * 諸元情報ファイルのヘルパークラス
//	 *
//	 * @author arimuram85
//	 *
//	 */
//	@Component
//	public class SpecCsvFileHelper {
//
//		/**
//		 * 諸元情報ファイル読込
//		 *
//		 * @param csvFilePath
//		 * @param messageColumnName
//		 * @param charset
//		 * @return
//		 */
//		public SpecCsvFileReadDto readSpecCsvFile(Path csvFilePath, String messageColumnName, String charset) {
//
//			// 項目に重複がないかチェック
//			this.checkDuplicateHeader(csvFilePath, charset);
//
//			List<Map<String, String>> readResult = new ArrayList<Map<String, String>>();
//
//			try (BufferedReader br = Files.newBufferedReader(csvFilePath, Charset.forName(charset))) {
//
//				// CSVを読み込む
//				CSVParser parser = CSVFormat.EXCEL // ExcelのCSV形式を指定
//						.withIgnoreEmptyLines(true) // 空行を無視する
//						.withFirstRecordAsHeader() // 最初の行をヘッダーとして読み飛ばす
//						.parse(br);
//
//				// CSVのヘッダーを取得
//				Map<String, Integer> headerMap = parser.getHeaderMap();
//
//				// CSVのデータ行数ループ
//				for (CSVRecord record : parser.getRecords()) {
//
//					// 列順を担保するためにLinkedHashMapで行データを保持
//					Map<String, String> rowMap = new LinkedHashMap<String, String>();
//
//					for (String header : headerMap.keySet()) {
//
//						// メッセージのカラムは読み取らない
//						if (header.equals(messageColumnName)) {
//							continue;
//						}
//
//						// データを保持
//						rowMap.put(header, record.get(header));
//					}
//
//					// 戻り値の読込結果に1行を設定
//					readResult.add(rowMap);
//				}
//
//			} catch (IOException e) {
//				throw new RuntimeException(e);
//			}
//
//			// DTOに設定して返却
//			SpecCsvFileReadDto readDto = new SpecCsvFileReadDto();
//			readDto.setReadResult(readResult);
//
//			return readDto;
//		}
//
//		/**
//		 * 項目に重複がないかチェック
//		 *
//		 * @param csvFilePath
//		 * @param charset
//		 */
//		private void checkDuplicateHeader(Path csvFilePath, String charset) {
//
//			try (BufferedReader br = Files.newBufferedReader(csvFilePath, Charset.forName(charset))) {
//
//				// CSVを読み込む
//				CSVParser parser = CSVFormat.EXCEL // ExcelのCSV形式を指定
//						.withIgnoreEmptyLines(true) // 空行を無視する
//						.withSkipHeaderRecord() // ヘッダーをスキップ(1行目からデータ行扱い）
//						.parse(br);
//
//				// ヘッダー行を抽出
//				CSVRecord headerRow = parser.getRecords().stream().findFirst().orElse(null);
//
//				if (headerRow != null) {
//
//					// ヘッダーを抽出
//					List<String> headers = new ArrayList<String>();
//					headerRow.forEach(header -> headers.add(header));
//
//					// 重複チェック用リスト
//					List<String> checkList = new ArrayList<String>();
//					// 重複リスト
//					List<String> duplicationList = new ArrayList<String>();
//
//					// 全てのヘッダーを処理
//					for (String header : headers) {
//
//						// 重複チェック用リストに存在するヘッダーの場合、重複リストに追加
//						if (checkList.contains(header)) {
//							if (!duplicationList.contains(header)) {
//								duplicationList.add(header);
//							}
//						}
//						// 初登場のヘッダーの場合、重複チェック用リストに追加。
//						else {
//							checkList.add(header);
//						}
//					}
//
//					// ヘッダーの重複がある場合、業務エラーとする
//					if (!CollectionUtils.isEmpty(duplicationList)) {
//						throw new ApplicationException(new Message("E_CM_SP0001", duplicationList.toString()));
//					}
//				}
//
//			} catch (IOException e) {
//				throw new RuntimeException(e);
//			}
//		}
//
//		/**
//		 * 諸元情報アップロード結果ファイル作成
//		 *
//		 * @param validationResultDto
//		 * @param csvFilePath
//		 * @param outDitPath
//		 * @param messageColumnName
//		 * @param readCharset
//		 * @param writeCharset
//		 * @return
//		 */
//		public ResultFileCreateDto createUploadResultFile(CsvUlCheckResultDto validationResultDto, Path csvFilePath,
//				Path outDirPath, String messageColumnName, String readCharset, String writeCharset) {
//
//			// CSVファイルを読込
//			SpecCsvFileReadDto readDto = this.readSpecCsvFile(csvFilePath, messageColumnName, readCharset);
//			List<Map<String, String>> readResult = readDto.getReadResult();
//
//			// 読込結果が0件の場合、何もせず終了
//			if (CollectionUtils.isEmpty(readResult)) {
//				return new ResultFileCreateDto();
//			}
//
//			// 読込結果からヘッダーを取得
//			List<String> headerList = new ArrayList<String>(readResult.get(0).keySet());
//
//			// ヘッダーにメッセージのカラムを追加
//			headerList.add(messageColumnName);
//
//			// ヘッダーを配列化（書き込みの際に要求される形）
//			String[] header = headerList.toArray(new String[headerList.size()]);
//
//			// アップロード結果ファイル作成結果DTOを初期化
//			ResultFileCreateDto createResultDto = this.initResultFileCreateDto(validationResultDto, readResult,
//					csvFilePath, outDirPath);
//
//			try (BufferedWriter infoBw = Files.newBufferedWriter(Paths.get(createResultDto.getSuccessFilePath()),
//					Charset.forName(writeCharset));
//					BufferedWriter errorBw = createResultDto.getFailFilePath() != null ? Files.newBufferedWriter(
//							Paths.get(createResultDto.getFailFilePath()), Charset.forName(writeCharset)) : null;) {
//
//				// インフォメーションCSV作成用
//				CSVPrinter infoPrinter = CSVFormat.EXCEL // ExcelのCSV形式を指定
//						.withHeader(header) // ヘッダの指定
//						.withQuoteMode(QuoteMode.ALL) // 値は常にクォート囲み
//						.print(infoBw);
//
//				// エラーCSV作成用
//				CSVPrinter errorPrinter = null;
//				if (errorBw != null) {
//					errorPrinter = CSVFormat.EXCEL // ExcelのCSV形式を指定
//							.withHeader(header) // ヘッダの指定
//							.withQuoteMode(QuoteMode.ALL) // 値は常にクォート囲み
//							.print(errorBw);
//				}
//
//				// 行数
//				int rowCnt = 1;
//
//				// CSVファイルの読込結果でループ
//				for (Map<String, String> rowMap : readResult) {
//
//					// 1行データを書込形式で取得
//					List<String> data = new ArrayList<String>(rowMap.values());
//
//					// 行に紐付くエラーと警告を取得
//					List<String> errors = !CollectionUtils.isEmpty(validationResultDto.getErrors())
//							? validationResultDto.getErrors().get(rowCnt)
//							: new ArrayList<String>();
//
//					List<String> warnings = !CollectionUtils.isEmpty(validationResultDto.getWarnings())
//							? validationResultDto.getWarnings().get(rowCnt)
//							: new ArrayList<String>();
//
//					// エラーがある行の場合
//					if (!CollectionUtils.isEmpty(errors)) {
//
//						// 1行データの末尾にエラーメッセージを追加
//						data.add(String.join(Consts.FULL_SPACE, errors));
//
//						// インフォメーションCSVファイルへ書き込み
//						infoPrinter.printRecord(data);
//
//						// エラーCSVファイルへ書き込み
//						errorPrinter.printRecord(data);
//					}
//					// 警告がある行の場合
//					else if (!CollectionUtils.isEmpty(warnings)) {
//
//						// 1行データの末尾に警告メッセージを追加
//						data.add(String.join(Consts.FULL_SPACE, warnings));
//
//						// インフォメーションCSVファイルへ書き込み
//						infoPrinter.printRecord(data);
//					}
//					// 正常な行の場合
//					else {
//						// インフォメーションCSVファイルへ書き込み
//						infoPrinter.printRecord(data);
//					}
//
//					// 行数をカウント
//					rowCnt++;
//				}
//
//			} catch (IOException e) {
//				throw new RuntimeException(e);
//			}
//
//			return createResultDto;
//		}
//
//		/**
//		 * アップロード結果ファイル作成結果DTOの初期化
//		 *
//		 * @param validationResultDto
//		 * @param readResult
//		 * @param csvFilePath
//		 * @param outDirPath
//		 * @return
//		 */
//		private ResultFileCreateDto initResultFileCreateDto(CsvUlCheckResultDto validationResultDto,
//				List<Map<String, String>> readResult, Path csvFilePath, Path outDirPath) {
//
//			// アップロード結果ファイル作成結果DTO
//			ResultFileCreateDto createResultDto = new ResultFileCreateDto();
//
//			// 総件数をセット
//			createResultDto.setTotalCount(readResult.size());
//
//			// エラーがあれば
//			// （エラー無し時はセットされずに初期値の0）
//			if (!CollectionUtils.isEmpty(validationResultDto.getErrors())) {
//				// 失敗件数をセット
//				createResultDto.setFailCount(validationResultDto.getErrors().size());
//			}
//
//			// 成功件数をセット（総件数 - 失敗件数）
//			createResultDto.setSuccessCount(createResultDto.getTotalCount() - createResultDto.getFailCount());
//
//			// CSVファイル名を取得
//			String uploadFileName = csvFilePath.getFileName().toString();
//
//			// 接頭辞を付けてインフォメーションファイル名、エラーファイル名を作成
//			String infoFileName = UlResultFilePrefix.INFO.getPrefix() + uploadFileName;
//			String errorFileName = UlResultFilePrefix.ERROR.getPrefix() + uploadFileName;
//
//			// ディレクトリパスをつけて成功ファイルパスとしてセット
//			createResultDto.setSuccessFilePath(outDirPath.toString() + File.separator + infoFileName);
//
//			// エラーがあれば、失敗ファイルパスもセット
//			if (0 != createResultDto.getFailCount()) {
//				createResultDto.setFailFilePath(outDirPath.toString() + File.separator + errorFileName);
//			}
//
//			return createResultDto;
//		}
//	}
//
//	// -------------------------------------------------------------------------
}
