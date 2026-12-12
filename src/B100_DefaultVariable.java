import java.util.ArrayList;

public class B100_DefaultVariable{
	//設定用条件
	static final String DefaultActualDate 	= "1941/12/08";	//入荷日管理しない場合の入荷実績日
	static final String DefaultExpDate 		= "3000/01/01";	//消費期限管理しない場合の消費期限
	static final String DefaultPtmsItemCd 	= "0001";		//基幹システム商品CD
	static final int ErrTxtDelete 			= 45;			//エラーで吐いたテキストデータの保持期間※これより古いデータは破棄
	static final int NormalTaxRate 			= 10;			//消費税率　※10%なら10
	static final int[] TaxRateList 			= {10,8,0};		//消費税率のリスト　※10%なら10　Ex）10,8,0
	
	static String[][] HaisyaDataLayoutPt;			//運送会社向け配車データ出力パターン ※個別開発ごとにHaisyaDataLayoutPt()修正
	static String[][] LayoutPt;						//荷主データ⇒送り状データ取り込みパターン　※個別開発ごとにLayoutPt()修正
	
	static String[][] ShimeDateList;					//1日～28日　末日99のリスト

	static boolean ActualDateUnControl;				//入荷日管理しない場合true※荷主毎パラメータマスタActualDateUnControl Seq = 0によって制御します
	
	static String[][] SearchWhList;					//倉庫リスト
	static String[][] WhList;							//倉庫リスト
	
	static String[][] SearchClGpList;					//検索用荷主グループ一覧
	static String[][] ClGpList;						//設定用荷主グループ一覧
	
	static String[][] SearchClList;					//検索用荷主一覧
	static String[][] ClList;							//設定用荷主一覧
	
	static String[][] SearchShippingCompanyList;	//検索用運送会社一覧
	static String[][] ShippingCompanyList;			//設定用運送会社一覧
	
	static String[][] SearchSupplierList;			//検索用仕入先リスト
	static String[][] SupplierList;					//設定用仕入先リスト
	
	static String[][] SearchDeliveryType01;
	static String[][] SearchDeliveryType02;
	static String[][] SearchDeliveryType03;
	static String[][] SearchDeliveryType04;
	static String[][] SearchDeliveryType05;

	static String[][] DeliveryType01;
	static String[][] DeliveryType02;
	static String[][] DeliveryType03;
	static String[][] DeliveryType04;
	static String[][] DeliveryType05;
	
	/*
	 マスタ優先区分　※データ優先：荷主届け先変換時にデータ優先する。マスタ優先（名称：届先変換マスタ⇒届先マスタ　住所：届先マスタの情報をひく）
	 当然に連携データに名称住所がなければマスタ情報をひく
	*/
	static String[][] SearchMstPriorityFirstFg;	
	static String[][] MstPriorityFirstFg;
	
	/**********************
	↓多言語対応
	**********************/
	static final String[][] LanguageList = {{"JP:Japanese","EN:English","ZH:Chinese","VN:Vietnamese"},{"JP","EN","ZH","VN"},{"Japanese","English","Chinese","Vietnamese"}};
	
	static String[][] SearchTaxFgList;				//検索条件：外税内税区分
	static String[][] TaxFgList;						//外税内税区分
	
	static String[][] SearchDelList;					//検索条件：削除区分
	static String[][] DelList;							//設定用削除区分
	
	static String[][] SearchAuthorityFG;				//検索条件：検索用ユーザー権限区分
	static String[][] AuthorityFG;						//設定用ユーザー権限区分
	
	static String[][] SearchLocType;					//ロケタイプ検索値{表示用,CD,名称,引当可能FG※引当対象なら1}
	static String[][] LocType;							//ロケタイプ設定値{表示用,CD,名称,引当可能FG※引当対象なら1}
	
	static String DefaultTroughLoc;					//スルー型運用の場合スルー引当用ロケ	※パラメータマスタに設定された値で上書きされる
	static String DefaultArrivalLoc;					//入荷時に格納されるロケ				※パラメータマスタに設定された値で上書きされる
	
	static String[][] SearchStatusList;				//検索条件：状況
	static String[][] StatusList;						//状況
	
	static  String[][] SearchWmsStatusList;			//検索条件：倉庫状況
	static  String[][] WmsStatusList;					//倉庫状況
	
	static String[][] DeliFeeNorm = {{"0:発日請求","1:着日請求"},{"0","1"},{"発日請求","着日請求"}};						//運賃請求基準　発請求/着請求
	
	
	static String[][] SearchArryvalFixFgList;		//検索条件：入荷状況リスト
	static String[][] ArryvalFixFgList;				//入荷状況リスト
	
	static String[][] SearchCautionTiming;			//検索条件：注意事項タイミング
	static String[][] CautionTiming;					//注意事項タイミング
	
	static String[][] SearchChildrenFGList;			//検索条件：親子区分
	static String[][] ChildrenFGList;					//親子区分
	
	static String[][] SearchTildFG;					//検索条件：温度帯 0:常温必須
	static String[][] TildFG;							//温度帯 0:常温必須
	
	static String[][] SearchReceiptStampFGList;		//検索条件：受領印区分
	static String[][] ReceiptStampFGList;			//受領印区分
	
	static String[][] SearchInvoiceStatusList;		//検索条件：請求区分
	static String[][] InvoiceStatusList;				//請求区分
	
	static String[][] SearchFeeFixFgList;			//検索条件：金額確定フラグ検索値(請求)
	static String[][] FeeFixFgList;					//金額確定フラグ設定値(請求)
	
	static String[][] SearchPayFixFgList;			//検索条件：金額確定フラグ検索値(支払)
	static String[][] PayFixFgList;					//金額確定フラグ設定値(支払)
	
	static String[][] SearchCODList;					//検索条件：代引区分
	static String[][] CODList;							//代引区分
	
	static String[][] SearchUnitTypeList;			//検索条件：荷姿タイプ
	static String[][] UnitTypeList;					//荷姿タイプ
	
	static final String[][] SearchPurposeList 		= {{"未指定","0:配達","1:直送","2:集荷","3:中継"},{"","0","1","2","3"},{"","配達","直送","集荷","中継"}};	//送り状目的区分
	static final String[][] PurposeList 				= {{"0:配達","1:配達","2:集荷","3:中継"},{"0","1","2","3"},{"配達","配達","集荷","中継"}};					//送り状目的区分
	
	static String[][] SearchAdjustReasonList;		//検索条件：調整理由
	static String[][] AdjustReasonList;				//調整理由
	
	static boolean ArrivalShipUnTgt;					//trueなら入荷時ロケも出荷対象にする
	static String[] ShipPlovisionUnTgtList;			//引当対象にしないロケタイプ
	
	static final String[][] SearchOnOffSwitch 		= {{"未指定","0:Off","1:On"},{"","0","1"},{"","Off","On"}};		//OｎOff　2択
	static final String[][] OnOffSwitch 				= {{"0:Off","1:On"},{"0","1"},{"Off","On"}};					//OｎOff　2択
	
	static final String[] SearchExactOrPrefix		= {"と一致","で始まる"};
	static final String[] SearchPrefixOrExact		= {"で始まる","と一致"};
	static final String[] SearchPartialOrUnPartial	= {"を含む","を含まない"};
	static final String[] SearchUnPartialOrPartial	= {"を含まない","を含む",};
	static final String   SearchExact 					= "と一致";
	static final String   SearchPartial 				= "を含む";
	static final String   SearchPrefix 				= "で始まる";
	static final String   SearchBlankAdd				= "空白文字を条件に追加";
	static final String   SearchFromTo 				= "～";
	
	static final String[] StockSortModeList			= {"ロケ順","商品CD順"};
	
	static final String[] SearchPriorityFirstFg 		= {"未指定","データ優先","マスタ優先"};
	static final String[] PriorityFirstFg 			= {"データ優先","マスタ優先"};
	
	static final String[][] SearchDeliveryTypeNoList= {{"未指定","01","02","03","04","05"},{"","1","2","3","4","5"},{"","01","02","03","04","05"}};	//検索条件：運送タイプNo
	static final String[][] DeliveryTypeNoList		= {{"01","02","03","04","05"},{"1","2","3","4","5"},{"01","02","03","04","05"}};				//運送タイプNo
	
	static final String   MdeChange 					= "モード切替";
	
	/*
	====================================================================
	↑設定確認済み
	====================================================================
	*/
	
	
	
	
	
	static int Cl_OldDataRenewDate = 93;				//これより古い荷主管理番号は先頭にOldつけて重複から外す

	//検索条件 登録条件選択リスト用配列設定
	
	static Object[][] RouteGloupList;				//自動配車グループリスト	
	static Object[][] SearchRouteGloupList;		//自動配車グループリスト検索条件用

	static String[] DeliveryWildCard;
	
	static Object[][] FeeLogicTypeList;			//運賃計算タイプ(請求)
	static Object[][] PayLogicTypeList;			//運賃計算タイプ(支払)
	
	static Object[][] WhFeeUnitList;				//倉庫入出荷保管料課金単位リスト
	static Object[][] WhFeeSummaryFgList;		//倉庫入出荷保管料集計区分リスト
	
	static String ShipForcedDeliCd;				//強制出荷届先Cｄ
	static String ShipForcedDeliDepartmentCd;	//強制出荷届先部署Cｄ

	/*
	荷主・運送会社ごとの個別開発時に追記していきます
	*/
	private static void HaisyaDataLayoutPt() {		//運送会社向け配車データ出力パターン
		HaisyaDataLayoutPt = new String[3][1];
		
		HaisyaDataLayoutPt[0][0] = "Normal:標準";
		HaisyaDataLayoutPt[1][0] = "Normal";
		HaisyaDataLayoutPt[2][0] = "標準";
	}
	private static void LayoutPt() {				//荷主データ⇒送り状データ取り込みパターン
		LayoutPt = new String[3][1];
		
		LayoutPt[0][0] = "Normal:標準";
		LayoutPt[1][0] = "Normal";
		LayoutPt[2][0] = "標準";
	}
	/*
	個別開発時の追記ここまで
	*/
	
	public static void DefaultVariable() {
		//ログイン⇒荷主決定時に前提情報を取得する
		//荷主選択処理後も呼び出されます
		WhList();						//倉庫一覧生成
		ClGpList();					//荷主グループ一覧生成
		ClList();						//荷主一覧生成
		ShippingCompanyList();		//運送会社一覧生成
		SupplierList();				//仕入先リスト
		
		ShimeList();					//締め日・締め条件リスト生成
		AuthorityFG();					//管理者ログイン時のみ権利権限設定
		
		HaisyaDataLayoutPt();		//運送会社向け配車データ出力パターン
		LayoutPt();					//荷主データ⇒送り状データ取り込みパターン
		
		DeliveryType();				//運送タイプ
		ClDefaultLoc();				//基本のロケーション
		AdjustReasonDefault();		//在庫調整理由少なくとも一つ作る ⇒在庫調整理由リスト生成
		
		ClParameterCheck();			//荷主別パラメータマスタの値チェック
		
		DefoultDelivery();			//基本の届け先を作る。超わがまま届先として出荷時前回納品より古い賞味期限不可・明細単位でロットがまとまってないとダメな届先に設定
		
		PlovisionSort();				//引当優先順位(賞味期限-ロット-ロケタイプ-残数量少ないもの順が基本)
		
		B100_LanguageControl.DefaultVariableControl();	//ログインユーザーの言語にあわせる
	}
	
	public static void ClParameterCheck() {
		ClParameterDefault();	//基本のパラメータ設定
		
		ClActualDateControl();	//入荷日管理するかどうか
		
		ShipPlovisionUnTgtList();	//引当対象に"しない"ロケーションの一覧
	}

	public static void ClParameterDefault() {
		ClActualDateControlDefault();		//パラメータマスタに入荷日管理しない設定で初期値設定
		ArrivalShipUnTgt();					//入荷時ロケ（ロケタイプ=8）を出荷対象にしない設定がなければ作る
	}
	
	
	private static void ClActualDateControl() {
		ActualDateUnControl = true;
		Object[][] ParameterMstWankoRtFromParaCd = M100_ParameterMstWankoRt.ParameterMstWankoRtFromParaCd("ActualDateUnControl",0);
		if(0<ParameterMstWankoRtFromParaCd.length) {
			for(int i=0;i<ParameterMstWankoRtFromParaCd.length;i++) {
				if(0==(int)ParameterMstWankoRtFromParaCd[i][M100_ParameterMstWankoRt.ColParaCdSeq]&&0==(int)ParameterMstWankoRtFromParaCd[i][M100_ParameterMstWankoRt.ColParaInt01]) {		//パラメータ数値項目01 = 0なら入荷日管理する
					ActualDateUnControl = false;
				}
			}
		}
	}
	
	private static void ShipPlovisionUnTgtList() {
		ArrivalShipUnTgt = true;
		Object[][] ParameterMstWankoRtFromParaCd = M100_ParameterMstWankoRt.ParameterMstWankoRtFromParaCd("ArrivalShipUnTgt",0);
		if(0<ParameterMstWankoRtFromParaCd.length) {
			for(int i=0;i<ParameterMstWankoRtFromParaCd.length;i++) {
				if(0==(int)ParameterMstWankoRtFromParaCd[i][M100_ParameterMstWankoRt.ColParaCdSeq]&&0==(int)ParameterMstWankoRtFromParaCd[i][M100_ParameterMstWankoRt.ColParaInt01]) {		//パラメータ数値項目01 = 0なら入荷日管理する
					ArrivalShipUnTgt = false;
				}
			}
		}
		if(ArrivalShipUnTgt) {
			ShipPlovisionUnTgtList = new String[3];
			ShipPlovisionUnTgtList[0]= "7";
			ShipPlovisionUnTgtList[1]= "8";
			ShipPlovisionUnTgtList[2]= "9";
		}else {
			ShipPlovisionUnTgtList = new String[2];
			ShipPlovisionUnTgtList[0]= "8";
			ShipPlovisionUnTgtList[1]= "9";
		}
	}
	
	private static void ArrivalShipUnTgt() {
		String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
		//パラメータマスタ特に入荷時ロケの取扱いされていなければ入荷時ロケ対象に"しない"で設定
		Object[][] SetString = {
					 {"ClWh"		,"1","0","Key"	,A00000_Main.ClWh}					//担当倉庫コード
					,{"ClCd"		,"1","0","Key"	,A00000_Main.ClCd}					//荷主コード
					,{"ParaCd"		,"1","0","Key"	,"ArrivalShipUnTgt"}				//パラメータコード
					,{"ParaCdSeq"	,"1","0","Key"	,"0"}								//ナンバリング
					,{"ParaName"	,"1","0",""	,"入時ロケ出荷非対象設定"}				//パラメータ名
					,{"ParaTxt01"	,"1","0",""	,"ParaInt01=1なら入荷時ロケを出荷対象にしない"}				//パラメータテキスト項目01
					,{"ParaTxt02"	,"1","0",""	,""}				//パラメータテキスト項目02
					,{"ParaTxt03"	,"1","0",""	,""}				//パラメータテキスト項目03
					,{"ParaTxt04"	,"1","0",""	,""}				//パラメータテキスト項目04
					,{"ParaTxt05"	,"1","0",""	,""}				//パラメータテキスト項目05
					,{"ParaTxt06"	,"1","0",""	,""}				//パラメータテキスト項目06
					,{"ParaTxt07"	,"1","0",""	,""}				//パラメータテキスト項目07
					,{"ParaTxt08"	,"1","0",""	,""}				//パラメータテキスト項目08
					,{"ParaTxt09"	,"1","0",""	,""}				//パラメータテキスト項目09
					,{"ParaTxt10"	,"1","0",""	,""}				//パラメータテキスト項目10
					,{"ParaInt01"	,"1","0",""	,"1"}				//パラメータ数値項目01
					,{"ParaInt02"	,"1","0",""	,"0"}				//パラメータ数値項目02
					,{"ParaInt03"	,"1","0",""	,"0"}				//パラメータ数値項目03
					,{"ParaInt04"	,"1","0",""	,"0"}				//パラメータ数値項目04
					,{"ParaInt05"	,"1","0",""	,"0"}				//パラメータ数値項目05
					,{"ParaInt06"	,"1","0",""	,"0"}				//パラメータ数値項目06
					,{"ParaInt07"	,"1","0",""	,"0"}				//パラメータ数値項目07
					,{"ParaInt08"	,"1","0",""	,"0"}				//パラメータ数値項目08
					,{"ParaInt09"	,"1","0",""	,"0"}				//パラメータ数値項目09
					,{"ParaInt10"	,"1","0",""	,"0"}				//パラメータ数値項目10
					,{"EntryDate"	,"1","0",""	,now_dtm}				//登録日
					,{"UpdateDate"	,"1","0",""	,now_dtm}				//更新日
					,{"EntryUser"	,"1","0",""	,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}				//登録者
					,{"UpdateUser"	,"1","0",""	,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}				//更新者
					};
		String tgt_table = "WM0000PARAMETER";
		String TgtDB = "WANKO";
		int non_msg_fg = 1;
		
		A100_InsertUpdateSQL.InsertUpdateOneRecord(SetString,tgt_table,TgtDB,non_msg_fg);
	}
	
	public static void AdjustReasonDefault() {
		String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
		//在庫調整理由"StockInventory01"　"棚卸在庫調整"無ければ作る
		Object[][] InventorySetString = {
					 {"ClCd"				,"1","0","Key"	,A00000_Main.ClCd}			//荷主コード
					,{"WhCd"				,"1","0","Key"	,A00000_Main.ClWh}			//倉庫コード
					,{"AdjustReasonCd"		,"1","0","Key"	,"StockInventory01"}		//調整理由コード
					,{"AdjustReasonName"	,"1","0",""		,"棚卸在庫調整"}			//調整理由名
					,{"EntryDate"			,"1","0",""		,now_dtm}					//登録日
					,{"UpdateDate"			,"1","0",""		,now_dtm}					//更新日
					,{"EntryUser"			,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}					//登録者
					,{"UpdateUser"			,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}					//更新者
					};
		
		String Inventorytgt_table = "WM0020AdjustReason";
		String InventoryTgtDB = "WANKO";
		int Inventorynon_msg_fg = 1;
		
		A100_InsertUpdateSQL.InsertUpdateOneRecord(InventorySetString,Inventorytgt_table,InventoryTgtDB,Inventorynon_msg_fg);
		
		//在庫調整理由"0000"　"一般調整"無ければ作る
		Object[][] SetString = {
					 {"ClCd"				,"1","0","Key"	,A00000_Main.ClCd}			//荷主コード
					,{"WhCd"				,"1","0","Key"	,A00000_Main.ClWh}			//倉庫コード
					,{"AdjustReasonCd"		,"1","0","Key"	,"0000"}					//調整理由コード
					,{"AdjustReasonName"	,"1","0",""		,"一般調整"}				//調整理由名
					,{"EntryDate"			,"1","0",""		,now_dtm}					//登録日
					,{"UpdateDate"			,"1","0",""		,now_dtm}					//更新日
					,{"EntryUser"			,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}					//登録者
					,{"UpdateUser"			,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}					//更新者
					};
		
		String tgt_table = "WM0020AdjustReason";
		String TgtDB = "WANKO";
		int non_msg_fg = 1;
		
		A100_InsertUpdateSQL.InsertUpdateOneRecord(SetString,tgt_table,TgtDB,non_msg_fg);
		
		ArrayList<String> SearchClCd 				= new ArrayList<String>();	//荷主コード
		ArrayList<String> SearchWhCd 				= new ArrayList<String>();	//倉庫コード
		ArrayList<String> SearchAdjustReasonCd		= new ArrayList<String>();	//調整理由コード
		ArrayList<String> SearchAdjustReasonName	= new ArrayList<String>();	//調整理由名
		boolean AllSearch = false;
		
		SearchClCd.add(A00000_Main.ClCd);
		SearchWhCd.add(A00000_Main.ClWh);
		
		Object[][] AdjustReasonRt	= M100_AdjustReasonRt.AdjustReasonRt(
																	SearchClCd,				//荷主コード
																	SearchWhCd,				//倉庫コード
																	SearchAdjustReasonCd,	//調整理由コード
																	SearchAdjustReasonName,	//調整理由名
																	AllSearch);
																	
		SearchAdjustReasonList	= new String[3][AdjustReasonRt.length+1];
		AdjustReasonList			= new String[3][AdjustReasonRt.length];
		
		SearchAdjustReasonList[0][0] = "未指定";
		SearchAdjustReasonList[1][0] = "";
		SearchAdjustReasonList[2][0] = "";
		
		for(int i=0;i<AdjustReasonRt.length;i++) {
			SearchAdjustReasonList[0][i+1] = (String)AdjustReasonRt[i][M100_AdjustReasonRt.ColAdjustReasonCd]+":"+(String)AdjustReasonRt[i][M100_AdjustReasonRt.ColAdjustReasonName];
			SearchAdjustReasonList[1][i+1] = (String)AdjustReasonRt[i][M100_AdjustReasonRt.ColAdjustReasonCd];
			SearchAdjustReasonList[2][i+1] = (String)AdjustReasonRt[i][M100_AdjustReasonRt.ColAdjustReasonName];
			
			AdjustReasonList[0][i] = (String)AdjustReasonRt[i][M100_AdjustReasonRt.ColAdjustReasonCd]+":"+(String)AdjustReasonRt[i][M100_AdjustReasonRt.ColAdjustReasonName];
			AdjustReasonList[1][i] = (String)AdjustReasonRt[i][M100_AdjustReasonRt.ColAdjustReasonCd];
			AdjustReasonList[2][i] = (String)AdjustReasonRt[i][M100_AdjustReasonRt.ColAdjustReasonName];
		}
		
		
	}
	private static void ClActualDateControlDefault() {
		String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
		//パラメータマスタ特に入荷予定日管理設定されていなければ入荷日管理"しない"で設定
		Object[][] SetString = {
					 {"ClWh"		,"1","0","Key"	,A00000_Main.ClWh}					//担当倉庫コード
					,{"ClCd"		,"1","0","Key"	,A00000_Main.ClCd}					//荷主コード
					,{"ParaCd"		,"1","0","Key"	,"ActualDateUnControl"}				//パラメータコード
					,{"ParaCdSeq"	,"1","0","Key"	,"0"}					//ナンバリング
					,{"ParaName"	,"1","0",""	,"入荷日管理設定"}			//パラメータ名
					,{"ParaTxt01"	,"1","0",""	,"ParaInt01=0なら入荷日管理する"}				//パラメータテキスト項目01
					,{"ParaTxt02"	,"1","0",""	,""}				//パラメータテキスト項目02
					,{"ParaTxt03"	,"1","0",""	,""}				//パラメータテキスト項目03
					,{"ParaTxt04"	,"1","0",""	,""}				//パラメータテキスト項目04
					,{"ParaTxt05"	,"1","0",""	,""}				//パラメータテキスト項目05
					,{"ParaTxt06"	,"1","0",""	,""}				//パラメータテキスト項目06
					,{"ParaTxt07"	,"1","0",""	,""}				//パラメータテキスト項目07
					,{"ParaTxt08"	,"1","0",""	,""}				//パラメータテキスト項目08
					,{"ParaTxt09"	,"1","0",""	,""}				//パラメータテキスト項目09
					,{"ParaTxt10"	,"1","0",""	,""}				//パラメータテキスト項目10
					,{"ParaInt01"	,"1","0",""	,"1"}				//パラメータ数値項目01
					,{"ParaInt02"	,"1","0",""	,"0"}				//パラメータ数値項目02
					,{"ParaInt03"	,"1","0",""	,"0"}				//パラメータ数値項目03
					,{"ParaInt04"	,"1","0",""	,"0"}				//パラメータ数値項目04
					,{"ParaInt05"	,"1","0",""	,"0"}				//パラメータ数値項目05
					,{"ParaInt06"	,"1","0",""	,"0"}				//パラメータ数値項目06
					,{"ParaInt07"	,"1","0",""	,"0"}				//パラメータ数値項目07
					,{"ParaInt08"	,"1","0",""	,"0"}				//パラメータ数値項目08
					,{"ParaInt09"	,"1","0",""	,"0"}				//パラメータ数値項目09
					,{"ParaInt10"	,"1","0",""	,"0"}				//パラメータ数値項目10
					,{"EntryDate"	,"1","0",""	,now_dtm}				//登録日
					,{"UpdateDate"	,"1","0",""	,now_dtm}				//更新日
					,{"EntryUser"	,"1","0",""	,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}				//登録者
					,{"UpdateUser"	,"1","0",""	,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}				//更新者
					};
		String tgt_table = "WM0000PARAMETER";
		String TgtDB = "WANKO";
		int non_msg_fg = 1;
		
		A100_InsertUpdateSQL.InsertUpdateOneRecord(SetString,tgt_table,TgtDB,non_msg_fg);
	}
	
	private static void DefoultDelivery() {
		String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
		//全部の届け先で出荷時前回納品より古い賞味期限不可設定は基本OFF
		String tgt_table = "WM0000PARAMETER";
		String TgtDB = "WANKO";
		int non_msg_fg = 1;
		
		Object[][] SetStringSelfishBanExpDateOldAll	={
				 {"ClWh"		,"1"	,"0"	,"Key"	,A00000_Main.ClWh	}					//倉庫コード
				,{"ClCd"		,"1"	,"0"	,"Key"	,A00000_Main.ClCd	}					//荷主コード
				,{"ParaCd"		,"1"	,"0"	,"Key"	,"BanAllExpDateOld"	}			//パラメータコード
				,{"ParaCdSeq"	,"1"	,"0"	,"Key"	,"0"	}								//ナンバリング
				,{"ParaName"	,"1"	,"0"	,""		,"全届先古い賞味期限禁止"	}			//パラメータ名
				,{"ParaTxt01"	,"1"	,"0"	,""		,"数値項目01=1なら　すべての届け先に前回より古い商品を引当しない"	}				//パラメータテキスト項目01
				,{"ParaTxt02"	,"1"	,"0"	,""		,""	}	//パラメータテキスト項目02
				,{"ParaTxt03"	,"1"	,"0"	,""		,""	}	//パラメータテキスト項目03
				,{"ParaTxt04"	,"1"	,"0"	,""		,""	}		//パラメータテキスト項目04
				,{"ParaTxt05"	,"1"	,"0"	,""		,""	}		//パラメータテキスト項目05
				,{"ParaTxt06"	,"1"	,"0"	,""		,""	}		//パラメータテキスト項目06
				,{"ParaTxt07"	,"1"	,"0"	,""		,""	}		//パラメータテキスト項目07
				,{"ParaTxt08"	,"1"	,"0"	,""		,""	}		//パラメータテキスト項目08
				,{"ParaTxt09"	,"1"	,"0"	,""		,""	}		//パラメータテキスト項目09
				,{"ParaTxt10"	,"1"	,"0"	,""		,""	}		//パラメータテキスト項目10
				,{"ParaInt01"	,"1"	,"0"	,""		,"0"	}	//パラメータ数値項目01
				,{"ParaInt02"	,"1"	,"0"	,""		,"0"	}	//パラメータ数値項目02
				,{"ParaInt03"	,"1"	,"0"	,""		,"0"	}	//パラメータ数値項目03
				,{"ParaInt04"	,"1"	,"0"	,""		,"0"	}	//パラメータ数値項目04
				,{"ParaInt05"	,"1"	,"0"	,""		,"0"	}	//パラメータ数値項目05
				,{"ParaInt06"	,"1"	,"0"	,""		,"0"	}	//パラメータ数値項目06
				,{"ParaInt07"	,"1"	,"0"	,""		,"0"	}	//パラメータ数値項目07
				,{"ParaInt08"	,"1"	,"0"	,""		,"0"	}	//パラメータ数値項目08
				,{"ParaInt09"	,"1"	,"0"	,""		,"0"	}	//パラメータ数値項目09
				,{"ParaInt10"	,"1"	,"0"	,""		,"0"	}	//パラメータ数値項目10
				,{"EntryDate"	,"1"	,"0"	,""		,now_dtm	}	//登録日
				,{"UpdateDate"	,"1"	,"0"	,""		,now_dtm	}	//更新日
				,{"EntryUser"	,"1"	,"0"	,""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName	}	//登録者
				,{"UpdateUser"	,"1"	,"0"	,""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName	}	//更新者
				};
		A100_InsertUpdateSQL.InsertUpdateOneRecord(SetStringSelfishBanExpDateOldAll,tgt_table,TgtDB,non_msg_fg);
		
		//全部の届け先で出荷ロットをまとめる設定は基本OFF
		Object[][] SetStringSelfishLotAll={
				 {"ClWh"		,"1"	,"0"	,"Key"	,A00000_Main.ClWh	}					//倉庫コード
				,{"ClCd"		,"1"	,"0"	,"Key"	,A00000_Main.ClCd	}					//荷主コード
				,{"ParaCd"		,"1"	,"0"	,"Key"	,"AllSelfishLot"	}					//パラメータコード
				,{"ParaCdSeq"	,"1"	,"0"	,"Key"	,"0"	}								//ナンバリング
				,{"ParaName"	,"1"	,"0"	,""		,"全届先ロット割禁止"	}				//パラメータ名
				,{"ParaTxt01"	,"1"	,"0"	,""		,"数値項目01=1なら　すべての届け先に明細に対してロット割れ禁止"	}				//パラメータテキスト項目01
				,{"ParaTxt02"	,"1"	,"0"	,""		,""	}			//パラメータテキスト項目02
				,{"ParaTxt03"	,"1"	,"0"	,""		,""	}			//パラメータテキスト項目03
				,{"ParaTxt04"	,"1"	,"0"	,""		,""	}			//パラメータテキスト項目04
				,{"ParaTxt05"	,"1"	,"0"	,""		,""	}			//パラメータテキスト項目05
				,{"ParaTxt06"	,"1"	,"0"	,""		,""	}			//パラメータテキスト項目06
				,{"ParaTxt07"	,"1"	,"0"	,""		,""	}			//パラメータテキスト項目07
				,{"ParaTxt08"	,"1"	,"0"	,""		,""	}			//パラメータテキスト項目08
				,{"ParaTxt09"	,"1"	,"0"	,""		,""	}			//パラメータテキスト項目09
				,{"ParaTxt10"	,"1"	,"0"	,""		,""	}			//パラメータテキスト項目10
				,{"ParaInt01"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目01
				,{"ParaInt02"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目02
				,{"ParaInt03"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目03
				,{"ParaInt04"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目04
				,{"ParaInt05"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目05
				,{"ParaInt06"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目06
				,{"ParaInt07"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目07
				,{"ParaInt08"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目08
				,{"ParaInt09"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目09
				,{"ParaInt10"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目10
				,{"EntryDate"	,"1"	,"0"	,""		,now_dtm	}	//登録日
				,{"UpdateDate"	,"1"	,"0"	,""		,now_dtm	}	//更新日
				,{"EntryUser"	,"1"	,"0"	,""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName	}	//登録者"}
				,{"UpdateUser"	,"1"	,"0"	,""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName	}	//更新者"}
				};
		A100_InsertUpdateSQL.InsertUpdateOneRecord(SetStringSelfishLotAll,tgt_table,TgtDB,non_msg_fg);
		//基本の届け先を作る。超わがまま届先として出荷時前回納品より古い賞味期限不可・明細単位でロットがまとまってないとダメな届先に設定
		tgt_table = "KM0040_DELIVERYMST";
		TgtDB = "NYANKO";
		non_msg_fg = 1;
		Object[][] SetStringDelivery = {
			  {"DECD"			,"1"	,"0"	,"Key"	,"SpecialSelfish0000"	}			//納品先コード
			 ,{"DepartmentCd"	,"1"	,"0"	,"Key"	,"0000"	}							//部署CD
			 ,{"DEName01"		,"1"	,"0"	,""		,"竹取かぐや（献上品受付係）"					}	//納品先表記名
			 ,{"DEName02"		,"1"	,"0"	,""		,"特定非営利活動法人竹取かぐや（献上品受付係）"	}	//納品先正式名
			 ,{"DEName03"		,"1"	,"0"	,""		,"竹取かぐや（献上品受付係）"					}	//納品先略名
			 ,{"Post"			,"1"	,"0"	,""		,"0000000"	}						//納品先郵便
			 ,{"Add01"			,"1"	,"0"	,""		,"The Dark Side of the Moon"	}	//納品先住所1
			 ,{"Add02"			,"1"	,"0"	,""		,""	}								//納品先住所2
			 ,{"Add03"			,"1"	,"0"	,""		,""	}								//納品先住所3
			 ,{"Tel"			,"1"	,"0"	,""		,"0745999999"	}					//納品先電話
			 ,{"Fax"			,"1"	,"0"	,""		,""	}								//納品先FAX
			 ,{"Mail"			,"1"	,"0"	,""		,""	}								//納品先MAIL
			 ,{"Com01"			,"1"	,"0"	,""		,"自動登録届先超わがままなので過去日付受け入れ不可・同一ロットまとめ指定"	}	//コメント1
			 ,{"Com02"			,"1"	,"0"	,""		,"マスタいじっても何度でも我満届先として復活します"	}							//コメント2
			 ,{"Com03"			,"1"	,"0"	,""		,""	}	//コメント3
			 ,{"PrefecturesCd"	,"1"	,"0"	,""		,"00"	}	//JIS県CD2桁
			 ,{"MunicipalityCd"	,"1"	,"0"	,""		,"00000"	}	//JIS市区町村CD5桁
			 ,{"PTMSCD"			,"1"	,"0"	,""		,""	}	//基幹システム発着地コード
			 ,{"EntryDate"		,"1"	,"0"	,""		,now_dtm	}	//データ登録日時
			 ,{"UpdateDate"		,"1"	,"0"	,""		,now_dtm	}	//データ更新日時
			 ,{"EntryUser"		,"1"	,"0"	,""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName	}	//登録者コード
			 ,{"UpdateUser"		,"1"	,"0"	,""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName	}	//更新者コード
			 ,{"FirstClient"	,"1"	,"0"	,""		,A00000_Main.ClCd	}	//登録した荷主CD
			 ,{"LastClient"		,"1"	,"0"	,""		,A00000_Main.ClCd	}	//更新した荷主CD
			 ,{"DelFg"			,"1"	,"0"	,""		,"0"	}	//"削除区分
			};
		A100_InsertUpdateSQL.InsertUpdateOneRecord(SetStringDelivery,tgt_table,TgtDB,non_msg_fg);
		
		tgt_table = "WM0000PARAMETER";
		TgtDB = "WANKO";
		non_msg_fg = 1;
		
		Object[][] SetStringSelfishBanExpDateOld	={
				 {"ClWh"		,"1"	,"0"	,"Key"	,A00000_Main.ClWh	}					//倉庫コード
				,{"ClCd"		,"1"	,"0"	,"Key"	,A00000_Main.ClCd	}					//荷主コード
				,{"ParaCd"		,"1"	,"0"	,"Key"	,"SelfishBanExpDateOld"	}				//パラメータコード
				,{"ParaCdSeq"	,"1"	,"0"	,"Key"	,"0"	}								//ナンバリング
				,{"ParaName"	,"1"	,"0"	,""		,"古い賞味期限禁止"	}					//パラメータ名
				,{"ParaTxt01"	,"1"	,"0"	,""		,"SpecialSelfish0000"	}				//パラメータテキスト項目01
				,{"ParaTxt02"	,"1"	,"0"	,""		,"0000"	}	//パラメータテキスト項目02
				,{"ParaTxt03"	,"1"	,"0"	,""		,"テキスト項目01：届け先CD　02：部署CDには　前回より古い商品を引当しない"	}	//パラメータテキスト項目03
				,{"ParaTxt04"	,"1"	,"0"	,""		,""	}		//パラメータテキスト項目04
				,{"ParaTxt05"	,"1"	,"0"	,""		,""	}		//パラメータテキスト項目05
				,{"ParaTxt06"	,"1"	,"0"	,""		,""	}		//パラメータテキスト項目06
				,{"ParaTxt07"	,"1"	,"0"	,""		,""	}		//パラメータテキスト項目07
				,{"ParaTxt08"	,"1"	,"0"	,""		,""	}		//パラメータテキスト項目08
				,{"ParaTxt09"	,"1"	,"0"	,""		,""	}		//パラメータテキスト項目09
				,{"ParaTxt10"	,"1"	,"0"	,""		,""	}		//パラメータテキスト項目10
				,{"ParaInt01"	,"1"	,"0"	,""		,"0"	}	//パラメータ数値項目01
				,{"ParaInt02"	,"1"	,"0"	,""		,"0"	}	//パラメータ数値項目02
				,{"ParaInt03"	,"1"	,"0"	,""		,"0"	}	//パラメータ数値項目03
				,{"ParaInt04"	,"1"	,"0"	,""		,"0"	}	//パラメータ数値項目04
				,{"ParaInt05"	,"1"	,"0"	,""		,"0"	}	//パラメータ数値項目05
				,{"ParaInt06"	,"1"	,"0"	,""		,"0"	}	//パラメータ数値項目06
				,{"ParaInt07"	,"1"	,"0"	,""		,"0"	}	//パラメータ数値項目07
				,{"ParaInt08"	,"1"	,"0"	,""		,"0"	}	//パラメータ数値項目08
				,{"ParaInt09"	,"1"	,"0"	,""		,"0"	}	//パラメータ数値項目09
				,{"ParaInt10"	,"1"	,"0"	,""		,"0"	}	//パラメータ数値項目10
				,{"EntryDate"	,"1"	,"0"	,""		,now_dtm	}	//登録日
				,{"UpdateDate"	,"1"	,"0"	,""		,now_dtm	}	//更新日
				,{"EntryUser"	,"1"	,"0"	,""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName	}	//登録者
				,{"UpdateUser"	,"1"	,"0"	,""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName	}	//更新者
				};
		A100_InsertUpdateSQL.InsertUpdateOneRecord(SetStringSelfishBanExpDateOld,tgt_table,TgtDB,non_msg_fg);
		
		tgt_table = "WM0000PARAMETER";
		TgtDB = "WANKO";
		non_msg_fg = 1;
		
		Object[][] SetStringSelfishLot={
				 {"ClWh"		,"1"	,"0"	,"Key"	,A00000_Main.ClWh	}					//倉庫コード
				,{"ClCd"		,"1"	,"0"	,"Key"	,A00000_Main.ClCd	}					//荷主コード
				,{"ParaCd"		,"1"	,"0"	,"Key"	,"SelfishLot"	}						//パラメータコード
				,{"ParaCdSeq"	,"1"	,"0"	,"Key"	,"0"	}								//ナンバリング
				,{"ParaName"	,"1"	,"0"	,""		,"ロット割禁止"	}						//パラメータ名
				,{"ParaTxt01"	,"1"	,"0"	,""		,"SpecialSelfish0000"	}				//パラメータテキスト項目01
				,{"ParaTxt02"	,"1"	,"0"	,""		,"0000"	}		//パラメータテキスト項目02
				,{"ParaTxt03"	,"1"	,"0"	,""		,"テキスト項目01：届け先CD　02：部署CDには　明細に対してロット割れ禁止"	}	//パラメータテキスト項目03
				,{"ParaTxt04"	,"1"	,"0"	,""		,""	}			//パラメータテキスト項目04
				,{"ParaTxt05"	,"1"	,"0"	,""		,""	}			//パラメータテキスト項目05
				,{"ParaTxt06"	,"1"	,"0"	,""		,""	}			//パラメータテキスト項目06
				,{"ParaTxt07"	,"1"	,"0"	,""		,""	}			//パラメータテキスト項目07
				,{"ParaTxt08"	,"1"	,"0"	,""		,""	}			//パラメータテキスト項目08
				,{"ParaTxt09"	,"1"	,"0"	,""		,""	}			//パラメータテキスト項目09
				,{"ParaTxt10"	,"1"	,"0"	,""		,""	}			//パラメータテキスト項目10
				,{"ParaInt01"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目01
				,{"ParaInt02"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目02
				,{"ParaInt03"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目03
				,{"ParaInt04"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目04
				,{"ParaInt05"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目05
				,{"ParaInt06"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目06
				,{"ParaInt07"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目07
				,{"ParaInt08"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目08
				,{"ParaInt09"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目09
				,{"ParaInt10"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目10
				,{"EntryDate"	,"1"	,"0"	,""		,now_dtm	}	//登録日
				,{"UpdateDate"	,"1"	,"0"	,""		,now_dtm	}	//更新日
				,{"EntryUser"	,"1"	,"0"	,""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName	}	//登録者"}
				,{"UpdateUser"	,"1"	,"0"	,""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName	}	//更新者"}
				};
		A100_InsertUpdateSQL.InsertUpdateOneRecord(SetStringSelfishLot,tgt_table,TgtDB,non_msg_fg);
		
		tgt_table = "KM0041_DELIVERY_COMVERSIONMST";
		TgtDB = "NYANKO";
		non_msg_fg = 1;
		
		Object[][] SetStringComversion	={
				  {"ClGpCD"				,"1"	,"0"	,"Key"	,A00000_Main.ClGp	}					//荷主グループコード
				 ,{"CL_DECD"			,"1"	,"0"	,"Key"	,"SpecialSelfish0000"	}				//荷主届け先コード
				 ,{"DECD"				,"1"	,"0"	,""		,"SpecialSelfish0000"	}				//届け先コード
				 ,{"DepartmentCd"		,"1"	,"0"	,""		,"0000"	}								//部署CD
				 ,{"SetName"			,"1"	,"0"	,""		,""	}									//送り状登録名
				 ,{"Com01"				,"1"	,"0"	,""		,""	}									//コメント01
				 ,{"Com02"				,"1"	,"0"	,""		,""	}									//コメント02
				 ,{"Com03"				,"1"	,"0"	,""		,""	}									//コメント03
				 ,{"Com04"				,"1"	,"0"	,""		,""	}									//コメント04
				 ,{"Com05"				,"1"	,"0"	,""		,""	}									//コメント05
				 ,{"EntryDate"			,"1"	,"0"	,""		,now_dtm	}							//データ登録日時
				 ,{"UpdateDate"			,"1"	,"0"	,""		,now_dtm	}							//データ更新日時
				 ,{"EntryUser"			,"1"	,"0"	,""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName	}		//登録者コード
				 ,{"UpdateUser"			,"1"	,"0"	,""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName	}		//更新者コード
				 ,{"DelFg"				,"1"	,"0"	,""		,"0"	}								//削除区分
				 ,{"MstPriorityFirstFg"	,"1"	,"0"	,""		,"0"	}								//届先マスタ優先フラグ
				};
		A100_InsertUpdateSQL.InsertUpdateOneRecord(SetStringComversion,tgt_table,TgtDB,non_msg_fg);
	}
	
	private static void PlovisionSort() {
		String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
		//引当優先順位
		String tgt_table = "WM0000PARAMETER";
		String TgtDB = "WANKO";
		int non_msg_fg = 1;
		
		Object[][] PlovisionSortMode={
				 {"ClWh"		,"1"	,"0"	,"Key"	,A00000_Main.ClWh	}					//倉庫コード
				,{"ClCd"		,"1"	,"0"	,"Key"	,A00000_Main.ClCd	}					//荷主コード
				,{"ParaCd"		,"1"	,"0"	,"Key"	,"PlovisionSortMode"	}				//パラメータコード
				,{"ParaCdSeq"	,"1"	,"0"	,"Key"	,"0"	}								//ナンバリング
				,{"ParaName"	,"1"	,"0"	,""		,"引当順序"	}							//パラメータ名
				,{"ParaTxt01"	,"1"	,"0"	,""		,"数値項目01=0なら賞味期限古い順-出荷ロケ⇒保管ロケ-ロット-入荷実績日-ロケ残数が少ないもの優先"	}			//パラメータテキスト項目01
				,{"ParaTxt02"	,"1"	,"0"	,""		,"数値項目01=1なら賞味期限古い順-出荷ロケ⇒保管ロケ-ロット-入荷実績日-ロケCD順"	}							//パラメータテキスト項目02
				,{"ParaTxt03"	,"1"	,"0"	,""		,""	}			//パラメータテキスト項目03
				,{"ParaTxt04"	,"1"	,"0"	,""		,""	}			//パラメータテキスト項目04
				,{"ParaTxt05"	,"1"	,"0"	,""		,""	}			//パラメータテキスト項目05
				,{"ParaTxt06"	,"1"	,"0"	,""		,""	}			//パラメータテキスト項目06
				,{"ParaTxt07"	,"1"	,"0"	,""		,""	}			//パラメータテキスト項目07
				,{"ParaTxt08"	,"1"	,"0"	,""		,""	}			//パラメータテキスト項目08
				,{"ParaTxt09"	,"1"	,"0"	,""		,""	}			//パラメータテキスト項目09
				,{"ParaTxt10"	,"1"	,"0"	,""		,""	}			//パラメータテキスト項目10
				,{"ParaInt01"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目01
				,{"ParaInt02"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目02
				,{"ParaInt03"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目03
				,{"ParaInt04"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目04
				,{"ParaInt05"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目05
				,{"ParaInt06"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目06
				,{"ParaInt07"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目07
				,{"ParaInt08"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目08
				,{"ParaInt09"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目09
				,{"ParaInt10"	,"1"	,"0"	,""		,"0"	}		//パラメータ数値項目10
				,{"EntryDate"	,"1"	,"0"	,""		,now_dtm	}	//登録日
				,{"UpdateDate"	,"1"	,"0"	,""		,now_dtm	}	//更新日
				,{"EntryUser"	,"1"	,"0"	,""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName	}	//登録者"}
				,{"UpdateUser"	,"1"	,"0"	,""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName	}	//更新者"}
				};
		A100_InsertUpdateSQL.InsertUpdateOneRecord(PlovisionSortMode,tgt_table,TgtDB,non_msg_fg);
		
	}
	
	
	private static void ClDefaultLoc() {
		String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
		String tgt_table = "WM0010LOCATIONMST";
		String TgtDB = "WANKO";
		int non_msg_fg = 1;
		
		DefaultTroughLoc			= "ZZZ2222222";	//スルー型運用の場合スルー引当用ロケ初期値
		DefaultArrivalLoc			= "NK00000000";	//入荷時に格納されるロケ初期値
		
		//スルー出荷用のロケーション"ZZZ2222222"つくる
		Object[][] SetStringTrough = {
				 {"ClCd"		,"1","0","Key"	,A00000_Main.ClCd}					//荷主コード
				,{"WhCd"		,"1","0","Key"	,A00000_Main.ClWh}					//倉庫コード
				,{"Loc"			,"1","0","Key"	,DefaultTroughLoc}				//ロケーション
				,{"LocName"		,"1","0",""		,"スルー出荷ロケ"}					//ロケーション名
				,{"LocType"		,"1","0",""		,"7"}								//ロケタイプ
				,{"EntryDate"	,"1","0",""		,now_dtm}							//登録日
				,{"UpdateDate"	,"1","0",""		,now_dtm}							//更新日
				,{"EntryUser"	,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}	//登録者
				,{"UpdateUser"	,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}	//更新者
				};
		
		
		A100_InsertUpdateSQL.InsertUpdateOneRecord(SetStringTrough,tgt_table,TgtDB,non_msg_fg);
		
		//入荷時ロケ"NK0000000"つくる
		Object[][] SetStringArrival = {
				 {"ClCd"		,"1","0","Key"	,A00000_Main.ClCd}					//荷主コード
				,{"WhCd"		,"1","0","Key"	,A00000_Main.ClWh}					//倉庫コード
				,{"Loc"			,"1","0","Key"	,DefaultArrivalLoc}				//ロケーション
				,{"LocName"		,"1","0",""		,"入荷時ロケ"}						//ロケーション名
				,{"LocType"		,"1","0",""		,"8"}								//ロケタイプ
				,{"EntryDate"	,"1","0",""		,now_dtm}							//登録日
				,{"UpdateDate"	,"1","0",""		,now_dtm}							//更新日
				,{"EntryUser"	,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}	//登録者
				,{"UpdateUser"	,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}	//更新者
				};
		A100_InsertUpdateSQL.InsertUpdateOneRecord(SetStringArrival,tgt_table,TgtDB,non_msg_fg);
		
		
		tgt_table = "WM0000PARAMETER";
		TgtDB = "WANKO";
		non_msg_fg = 1;
		//パラメータマスタにスルー出荷用のロケーション設定
		Object[][] SetStringTroughPara = {
				 {"ClWh"		,"1","0","Key"	,A00000_Main.ClWh}					//担当倉庫コード
				,{"ClCd"		,"1","0","Key"	,A00000_Main.ClCd}					//荷主コード
				,{"ParaCd"		,"1","0","Key"	,"DefaultTroughLoc"}				//パラメータコード
				,{"ParaCdSeq"	,"1","0","Key"	,"0"}							//ナンバリング
				,{"ParaName"	,"1","0",""	,"スルー出荷時ロケ"}					//パラメータ名
				,{"ParaTxt01"	,"1","0",""	,"ParaTxt02に格納されたロケコードでスルー出荷時在庫制御"}	//パラメータテキスト項目01
				,{"ParaTxt02"	,"1","0",""	,DefaultTroughLoc}										//パラメータテキスト項目02
				,{"ParaTxt03"	,"1","0",""	,""}				//パラメータテキスト項目03
				,{"ParaTxt04"	,"1","0",""	,""}				//パラメータテキスト項目04
				,{"ParaTxt05"	,"1","0",""	,""}				//パラメータテキスト項目05
				,{"ParaTxt06"	,"1","0",""	,""}				//パラメータテキスト項目06
				,{"ParaTxt07"	,"1","0",""	,""}				//パラメータテキスト項目07
				,{"ParaTxt08"	,"1","0",""	,""}				//パラメータテキスト項目08
				,{"ParaTxt09"	,"1","0",""	,""}				//パラメータテキスト項目09
				,{"ParaTxt10"	,"1","0",""	,""}				//パラメータテキスト項目10
				,{"ParaInt01"	,"1","0",""	,"0"}				//パラメータ数値項目01
				,{"ParaInt02"	,"1","0",""	,"0"}				//パラメータ数値項目02
				,{"ParaInt03"	,"1","0",""	,"0"}				//パラメータ数値項目03
				,{"ParaInt04"	,"1","0",""	,"0"}				//パラメータ数値項目04
				,{"ParaInt05"	,"1","0",""	,"0"}				//パラメータ数値項目05
				,{"ParaInt06"	,"1","0",""	,"0"}				//パラメータ数値項目06
				,{"ParaInt07"	,"1","0",""	,"0"}				//パラメータ数値項目07
				,{"ParaInt08"	,"1","0",""	,"0"}				//パラメータ数値項目08
				,{"ParaInt09"	,"1","0",""	,"0"}				//パラメータ数値項目09
				,{"ParaInt10"	,"1","0",""	,"0"}				//パラメータ数値項目10
				,{"EntryDate"	,"1","0",""	,now_dtm}			//登録日
				,{"UpdateDate"	,"1","0",""	,now_dtm}			//更新日
				,{"EntryUser"	,"1","0",""	,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}				//登録者
				,{"UpdateUser"	,"1","0",""	,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}				//更新者
				};
		A100_InsertUpdateSQL.InsertUpdateOneRecord(SetStringTroughPara,tgt_table,TgtDB,non_msg_fg);
		
		//パラメータマスタに入荷時用のロケーション設定
		Object[][] SetStringArrivalPara = {
				 {"ClWh"		,"1","0","Key"	,A00000_Main.ClWh}					//担当倉庫コード
				,{"ClCd"		,"1","0","Key"	,A00000_Main.ClCd}					//荷主コード
				,{"ParaCd"		,"1","0","Key"	,"DefaultArrivalLoc"}				//パラメータコード
				,{"ParaCdSeq"	,"1","0","Key"	,"0"}													//ナンバリング
				,{"ParaName"	,"1","0",""	,"入荷時ロケ"}												//パラメータ名
				,{"ParaTxt01"	,"1","0",""	,"入荷時ParaTxt02に格納されたロケコードに在庫増"}			//パラメータテキスト項目01
				,{"ParaTxt02"	,"1","0",""	,DefaultArrivalLoc}										//パラメータテキスト項目02
				,{"ParaTxt03"	,"1","0",""	,""}				//パラメータテキスト項目03
				,{"ParaTxt04"	,"1","0",""	,""}				//パラメータテキスト項目04
				,{"ParaTxt05"	,"1","0",""	,""}				//パラメータテキスト項目05
				,{"ParaTxt06"	,"1","0",""	,""}				//パラメータテキスト項目06
				,{"ParaTxt07"	,"1","0",""	,""}				//パラメータテキスト項目07
				,{"ParaTxt08"	,"1","0",""	,""}				//パラメータテキスト項目08
				,{"ParaTxt09"	,"1","0",""	,""}				//パラメータテキスト項目09
				,{"ParaTxt10"	,"1","0",""	,""}				//パラメータテキスト項目10
				,{"ParaInt01"	,"1","0",""	,"0"}				//パラメータ数値項目01
				,{"ParaInt02"	,"1","0",""	,"0"}				//パラメータ数値項目02
				,{"ParaInt03"	,"1","0",""	,"0"}				//パラメータ数値項目03
				,{"ParaInt04"	,"1","0",""	,"0"}				//パラメータ数値項目04
				,{"ParaInt05"	,"1","0",""	,"0"}				//パラメータ数値項目05
				,{"ParaInt06"	,"1","0",""	,"0"}				//パラメータ数値項目06
				,{"ParaInt07"	,"1","0",""	,"0"}				//パラメータ数値項目07
				,{"ParaInt08"	,"1","0",""	,"0"}				//パラメータ数値項目08
				,{"ParaInt09"	,"1","0",""	,"0"}				//パラメータ数値項目09
				,{"ParaInt10"	,"1","0",""	,"0"}				//パラメータ数値項目10
				,{"EntryDate"	,"1","0",""	,now_dtm}			//登録日
				,{"UpdateDate"	,"1","0",""	,now_dtm}			//更新日
				,{"EntryUser"	,"1","0",""	,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}				//登録者
				,{"UpdateUser"	,"1","0",""	,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}				//更新者
				};
		A100_InsertUpdateSQL.InsertUpdateOneRecord(SetStringArrivalPara,tgt_table,TgtDB,non_msg_fg);
		
		Object[][] ParameterDefaultTroughLoc = M100_ParameterMstWankoRt.ParameterMstWankoRtFromParaCd("DefaultTroughLoc",0);
		if(0<ParameterDefaultTroughLoc.length) {
			DefaultTroughLoc 		= (String)ParameterDefaultTroughLoc[0][M100_ParameterMstWankoRt.ColParaTxt02];
		}
		Object[][] ParameterDefaultArrivalLoc = M100_ParameterMstWankoRt.ParameterMstWankoRtFromParaCd("DefaultArrivalLoc",0);
		if(0<ParameterDefaultArrivalLoc.length) {
			DefaultArrivalLoc		= (String)ParameterDefaultArrivalLoc[0][M100_ParameterMstWankoRt.ColParaTxt02];
		}
	}

	public static void WhList() {
		ArrayList<String> SearchWHCD = new ArrayList<String>();
		ArrayList<String> SearchWHName = new ArrayList<String>();
		ArrayList<String> SearchPost = new ArrayList<String>();
		ArrayList<String> SearchAdd = new ArrayList<String>();
		ArrayList<String> SearchTel = new ArrayList<String>();
		ArrayList<String> SearchFax = new ArrayList<String>();
		ArrayList<String> SearchMail = new ArrayList<String>();
		ArrayList<String> SearchCom = new ArrayList<String>();
		ArrayList<String> SearchPTMSCD = new ArrayList<String>();
		boolean AllSearch = true;
		
		Object[][] WhMstRt = M100_WhMstRt.WhMstRt(
					SearchWHCD,SearchWHName,SearchPost,
					SearchAdd,SearchTel,SearchFax,SearchMail,
					SearchCom,SearchPTMSCD,
					AllSearch);
				
		WhList 		= new String[3][WhMstRt.length];				//倉庫リスト
		SearchWhList 	= new String[3][WhMstRt.length+1];				//倉庫リスト
		
		SearchWhList[0][0] = "未指定";
		SearchWhList[1][0] = "";
		SearchWhList[2][0] = "";
		
		
		for(int i=0;i<WhMstRt.length;i++) {
			WhList[0][i] = "" + WhMstRt[i][M100_WhMstRt.ColNoWHCD] + ":" + WhMstRt[i][M100_WhMstRt.ColNoWHName];
			WhList[1][i] = "" + WhMstRt[i][M100_WhMstRt.ColNoWHCD];
			WhList[2][i] = "" + WhMstRt[i][1];
			
			SearchWhList[0][i+1] = "" + WhMstRt[i][M100_WhMstRt.ColNoWHCD] + ":" + WhMstRt[i][M100_WhMstRt.ColNoWHName];
			SearchWhList[1][i+1] = "" + WhMstRt[i][M100_WhMstRt.ColNoWHCD];
			SearchWhList[2][i+1] = "" + WhMstRt[i][M100_WhMstRt.ColNoWHName];
		}
	}
	
	public static void ClGpList() {
		ArrayList<String> SearchClGpCD = new ArrayList<String>();
		ArrayList<String> SearchCLGpName = new ArrayList<String>();
		ArrayList<String> SearchPost = new ArrayList<String>();
		ArrayList<String> SearchAdd = new ArrayList<String>();
		ArrayList<String> SearchTel = new ArrayList<String>();
		ArrayList<String> SearchFax = new ArrayList<String>();
		ArrayList<String> SearchMail = new ArrayList<String>();
		ArrayList<String> SearchCom = new ArrayList<String>();
		boolean AllSearch = true;
		
		Object[][] ClGpMstRt = M100_ClGpMstRt.ClGpMstRt(
					SearchClGpCD,SearchCLGpName,SearchPost,
					SearchAdd,SearchTel,SearchFax,SearchMail,SearchCom,AllSearch);
		
		SearchClGpList 	= new String[3][ClGpMstRt.length+1];				//検索用荷主グループ一覧
		ClGpList 			= new String[3][ClGpMstRt.length];					//設定用荷主グループ一覧
		
		SearchClGpList[0][0] = "未指定";
		SearchClGpList[1][0] = "";
		SearchClGpList[2][0] = "";
		
		for(int i=0;i<ClGpMstRt.length;i++) {
			ClGpList[0][i] = "" + ClGpMstRt[i][M100_ClGpMstRt.ColClGpCD] + ":" + ClGpMstRt[i][M100_ClGpMstRt.ColCLGpName01];
			ClGpList[1][i] = "" + ClGpMstRt[i][M100_ClGpMstRt.ColClGpCD];
			ClGpList[2][i] = "" + ClGpMstRt[i][M100_ClGpMstRt.ColCLGpName01];
			
			SearchClGpList[0][i+1] = "" + ClGpMstRt[i][M100_ClGpMstRt.ColClGpCD] + ":" + ClGpMstRt[i][M100_ClGpMstRt.ColCLGpName01];
			SearchClGpList[1][i+1] = "" + ClGpMstRt[i][M100_ClGpMstRt.ColClGpCD];
			SearchClGpList[2][i+1] = "" + ClGpMstRt[i][M100_ClGpMstRt.ColCLGpName01];
		}
	}
	
	public static void ClList() {
		ArrayList<String> SearchClGpCD = new ArrayList<String>();
		ArrayList<String> SearchCLCD = new ArrayList<String>();
		ArrayList<String> SearchCLName = new ArrayList<String>();
		ArrayList<String> SearchPost = new ArrayList<String>();
		ArrayList<String> searchAdd = new ArrayList<String>();
		ArrayList<String> SearchTel = new ArrayList<String>();
		ArrayList<String> SearchFax = new ArrayList<String>();
		ArrayList<String> SearchMail = new ArrayList<String>();
		ArrayList<String> SearchCom = new ArrayList<String>();
		ArrayList<String> SearchWHCD = new ArrayList<String>();
		boolean AllSearch = true;
		
		Object[][] ClMstRt = M100_ClMstRt.ClMstRt(
					SearchClGpCD,SearchCLCD,SearchCLName,SearchPost,searchAdd,
					SearchTel,SearchFax,SearchMail,SearchCom,SearchWHCD,AllSearch);
		

		SearchClList 	= new String[3][ClMstRt.length+1];			//検索用荷主グループ一覧
		ClList 		= new String[3][ClMstRt.length];			//設定用荷主グループ一覧
		
		SearchClList[0][0] = "未指定";
		SearchClList[1][0] = "";
		SearchClList[2][0] = "";
		
		for(int i=0;i<ClMstRt.length;i++) {
			ClList[0][i] = "" + ClMstRt[i][M100_ClMstRt.Colcl_cd] + ":" + ClMstRt[i][M100_ClMstRt.ColCLName01];
			ClList[1][i] = "" + ClMstRt[i][M100_ClMstRt.Colcl_cd];
			ClList[2][i] = "" + ClMstRt[i][M100_ClMstRt.ColCLName01];
			
			SearchClList[0][i+1] = "" + ClMstRt[i][M100_ClMstRt.Colcl_cd] + ":" + ClMstRt[i][M100_ClMstRt.ColCLName01];
			SearchClList[1][i+1] = "" + ClMstRt[i][M100_ClMstRt.Colcl_cd];
			SearchClList[2][i+1] = "" + ClMstRt[i][M100_ClMstRt.ColCLName01];
		}
	}
	
	public static void ShippingCompanyList() {
		ArrayList<String> SearchShippingCompanyCd = new ArrayList<String>();
		ArrayList<String> SearchCompanyName = new ArrayList<String>();
		ArrayList<String> SearchPost = new ArrayList<String>();
		ArrayList<String> SearchAdd = new ArrayList<String>();
		ArrayList<String> SearchTel = new ArrayList<String>();
		ArrayList<String> SearchFax = new ArrayList<String>();
		ArrayList<String> SearchMail = new ArrayList<String>();
		ArrayList<String> SearchCom = new ArrayList<String>();
		boolean AllSearch = true;
		
		Object[][] ShippingCompanyMstRt = M100_ShippingCompanyMstRt.ShippingCompanyMstRt(
					SearchShippingCompanyCd,SearchCompanyName,SearchPost,SearchAdd,
					SearchTel,SearchFax,SearchMail,SearchCom,AllSearch);
		
		SearchShippingCompanyList 	= new String[3][ShippingCompanyMstRt.length+1];		//検索用荷主グループ一覧
		ShippingCompanyList 		= new String[3][ShippingCompanyMstRt.length];			//設定用荷主グループ一覧
		
		SearchShippingCompanyList[0][0] = "未指定";
		SearchShippingCompanyList[1][0] = "";
		SearchShippingCompanyList[2][0] = "";
		
		for(int i=0;i<ShippingCompanyMstRt.length;i++) {
			ShippingCompanyList[0][i] = "" + ShippingCompanyMstRt[i][M100_ShippingCompanyMstRt.ColShippingCompanyCd] + ":" + ShippingCompanyMstRt[i][M100_ShippingCompanyMstRt.ColShippingCompanyName01];
			ShippingCompanyList[1][i] = "" + ShippingCompanyMstRt[i][M100_ShippingCompanyMstRt.ColShippingCompanyCd];
			ShippingCompanyList[2][i] = "" + ShippingCompanyMstRt[i][M100_ShippingCompanyMstRt.ColShippingCompanyName01];
			
			SearchShippingCompanyList[0][i+1] = "" + ShippingCompanyMstRt[i][M100_ShippingCompanyMstRt.ColShippingCompanyCd] + ":" + ShippingCompanyMstRt[i][M100_ShippingCompanyMstRt.ColShippingCompanyName01];
			SearchShippingCompanyList[1][i+1] = "" + ShippingCompanyMstRt[i][M100_ShippingCompanyMstRt.ColShippingCompanyCd];
			SearchShippingCompanyList[2][i+1] = "" + ShippingCompanyMstRt[i][M100_ShippingCompanyMstRt.ColShippingCompanyName01];
		}
	}
	
	public static void SupplierList() {
		//仕入先　0000000　強制入庫なければ作る
		String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
		Object[][] SetString = {
				 {"ClWh"			,"1","0","Key"	,A00000_Main.ClWh}	//担当倉庫
				,{"ClCd"			,"1","0","Key"	,A00000_Main.ClCd}	//荷主CD
				,{"SPCd"			,"1","0","Key"	,"0000000"}			//仕入先コード
				,{"SPName01"		,"1","0",""		,"強制入庫"}		//仕入先表記名
				,{"SPName02"		,"1","0",""		,""}				//仕入先正式名
				,{"SPName03"		,"1","0",""		,""}				//仕入先略名
				,{"SPPost"			,"1","0",""		,""}				//仕入先郵便
				,{"SPAdd01"			,"1","0",""		,""}				//仕入先住所1
				,{"SPAdd02"			,"1","0",""		,""}				//仕入先住所2
				,{"SPAdd03"			,"1","0",""		,""}				//仕入先住所3
				,{"SPTel"			,"1","0",""		,""}				//仕入先電話
				,{"SPFax"			,"1","0",""		,""}				//仕入先FAX
				,{"SPMail"			,"1","0",""		,""}				//仕入先MAIL
				,{"Com01"			,"1","0",""		,""}				//コメント1
				,{"Com02"			,"1","0",""		,""}				//コメント2
				,{"Com03"			,"1","0",""		,""}				//コメント3
				,{"PTMSCDBMN"		,"1","0",""		,""}				//基幹SYSコード（部門）
				,{"PTMSCDNINUSHI"	,"1","0",""		,""}				//基幹SYSコード（荷主）
				,{"PaySite"			,"1","0",""		,"1"}				//支払いサイト（月数）
				,{"PayDate"			,"1","0",""		,"99"}				//支払日　末日＝99
				,{"ShimeDate"		,"1","0",""		,"99"}				//末日＝99
				,{"EntryDate"		,"1","0",""		,now_dtm}			//登録日
				,{"UpdateDate"		,"1","0",""		,now_dtm}			//更新日
				,{"EntryUser"		,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}	//登録者
				,{"UpdateUser"		,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}	//更新者
				,{"DECD"			,"1","0",""		,""}				//納品先コード
				,{"DepartmentCd"	,"1","0",""		,""}				//部署CD
				};
		String tgt_table = "WM0010Supplier";
		String TgtDB = "WANKO";
		int non_msg_fg = 1;
		
		A100_InsertUpdateSQL.InsertUpdateOneRecord(SetString,tgt_table,TgtDB,non_msg_fg);
		
		ArrayList<String> SearchClWh = new ArrayList<String>(); 			//担当倉庫
		ArrayList<String> SearchClCd = new ArrayList<String>();				//荷主CD
		ArrayList<String> SearchSPCd = new ArrayList<String>();				//仕入先コード
		ArrayList<String> SearchSPName = new ArrayList<String>();			//仕入先名
		ArrayList<String> SearchSPPost = new ArrayList<String>();			//仕入先郵便
		ArrayList<String> SearchSPAdd = new ArrayList<String>();			//仕入先住所
		ArrayList<String> SearchSPTel = new ArrayList<String>();			//仕入先電話
		ArrayList<String> SearchSPFax = new ArrayList<String>();			//仕入先FAX
		ArrayList<String> SearchSPMail = new ArrayList<String>();			//仕入先MAIL
		ArrayList<String> SearchCom = new ArrayList<String>();				//コメント
		ArrayList<String> SearchPTMSCDBMN = new ArrayList<String>();		//基幹Sysコード（部門）
		ArrayList<String> SearchPTMSCDNINUSHI = new ArrayList<String>();	//基幹Sysコード（荷主）
		ArrayList<Integer> SearchPaySiteStr = new ArrayList<Integer>();		//支払いサイト（月数）開始
		ArrayList<Integer> SearchPayDateStr = new ArrayList<Integer>();		//支払日（日＝99）開始
		ArrayList<Integer> SearchShimeDateStr = new ArrayList<Integer>();	//締め日（末日＝99）開始
		ArrayList<Integer> SearchPaySiteEnd = new ArrayList<Integer>();		//支払いサイト（月数）終了
		ArrayList<Integer> SearchPayDateEnd = new ArrayList<Integer>();		//支払日（日＝99）終了
		ArrayList<Integer> SearchShimeDateEnd = new ArrayList<Integer>();	//締め日（末日＝99）終了
		ArrayList<String> SearchDECD = new ArrayList<String>();				//納品先コード
		ArrayList<String> SearchDepartmentCd = new ArrayList<String>();		//部署CD
		boolean AllSearch = false;
		
		SearchClWh.add(A00000_Main.ClWh);
		SearchClCd.add(A00000_Main.ClCd);
		
		Object[][] SupplierRt = M100_SupplierRt.SupplierRt(
				SearchClWh,				//担当倉庫
				SearchClCd,				//荷主CD
				SearchSPCd,				//仕入先コード
				SearchSPName,			//仕入先名
				SearchSPPost,			//仕入先郵便
				SearchSPAdd,			//仕入先住所
				SearchSPTel,			//仕入先電話
				SearchSPFax,			//仕入先FAX
				SearchSPMail,			//仕入先MAIL
				SearchCom,				//コメント
				SearchPTMSCDBMN,		//基幹Sysコード（部門）
				SearchPTMSCDNINUSHI,	//基幹Sysコード（荷主）
				SearchPaySiteStr,		//支払いサイト（月数）開始
				SearchPayDateStr,		//支払日（日＝99）開始
				SearchShimeDateStr,		//締め日（末日＝99）開始
				SearchPaySiteEnd,		//支払いサイト（月数）終了
				SearchPayDateEnd,		//支払日（日＝99）終了
				SearchShimeDateEnd,		//締め日（末日＝99）終了
				SearchDECD,				//納品先コード
				SearchDepartmentCd,		//部署CD
				AllSearch);
		
		SearchSupplierList = new String[3][SupplierRt.length+1];
		SupplierList = new String[3][SupplierRt.length];
		
		SearchSupplierList[0][0] = "未指定";
		SearchSupplierList[1][0] = "";
		SearchSupplierList[2][0] = "";
		
		for(int i=0;i<SupplierRt.length;i++) {
			SearchSupplierList[0][i+1] = SupplierRt[i][M100_SupplierRt.ColSPCd]+":"+SupplierRt[i][M100_SupplierRt.ColSPName01];
			SearchSupplierList[1][i+1] = ""+SupplierRt[i][M100_SupplierRt.ColSPCd];
			SearchSupplierList[2][i+1] = ""+SupplierRt[i][M100_SupplierRt.ColSPName01];
			
			SupplierList[0][i] = SupplierRt[i][M100_SupplierRt.ColSPCd]+":"+SupplierRt[i][M100_SupplierRt.ColSPName01];
			SupplierList[1][i] = ""+SupplierRt[i][M100_SupplierRt.ColSPCd];
			SupplierList[2][i] = ""+SupplierRt[i][M100_SupplierRt.ColSPName01];
		}
	}
	
	public static void DeliveryType() {
		//運送タイプマスタ00無ければつくる
		String tgt_table = "KM0050_DELIVERY_TYPEMST";
		String[][] field_name = new String[7][3];
		String[][] entry_data = new String[5][7];
		String[] judg_field = new String[2];
		String[][] judg_data = new String[5][2];
		String TgtDB = "NYANKO";
		int non_msg_fg = 1;
		String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
		
		field_name[0][0] = "DeliveryTypeNo";	//タイプ番号
		field_name[1][0] = "DeliveryTypeCd";	//運送タイプコード
		field_name[2][0] = "DeliveryTypeName";	//運送タイプ名
		field_name[3][0] = "EntryDate";			//データ登録日時
		field_name[4][0] = "UpdateDate";		//データ更新日時
		field_name[5][0] = "EntryUser";			//登録者コード
		field_name[6][0] = "UpdateUser";		//更新者コード

		field_name[0][1] = "1";	//タイプ番号
		field_name[1][1] = "1";	//運送タイプコード
		field_name[2][1] = "1";	//運送タイプ名
		field_name[3][1] = "1";	//データ登録日時
		field_name[4][1] = "1";	//データ更新日時
		field_name[5][1] = "1";	//登録者コード
		field_name[6][1] = "1";	//更新者コード

		field_name[0][2] = "0";	//タイプ番号
		field_name[1][2] = "0";	//運送タイプコード
		field_name[2][2] = "0";	//運送タイプ名
		field_name[3][2] = "0";	//データ登録日時
		field_name[4][2] = "0";	//データ更新日時
		field_name[5][2] = "0";	//登録者コード
		field_name[6][2] = "0";	//更新者コード

		judg_field[0] = "DeliveryTypeNo";	//タイプ番号
		judg_field[1] = "DeliveryTypeCd";	//運送タイプコード

		entry_data[0][0] = "1";
		entry_data[0][1] = "00";
		entry_data[0][2] = "タイプ01標準";
		entry_data[0][3] = now_dtm;
		entry_data[0][4] = now_dtm;
		entry_data[0][5] = "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;
		entry_data[0][6] = "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;

		judg_data[0][0] = "1";
		judg_data[0][1] = "00";

		entry_data[1][0] = "2";
		entry_data[1][1] = "00";
		entry_data[1][2] = "タイプ02標準";
		entry_data[1][3] = now_dtm;
		entry_data[1][4] = now_dtm;
		entry_data[1][5] = "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;
		entry_data[1][6] = "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;

		judg_data[1][0] = "2";
		judg_data[1][1] = "00";

		entry_data[2][0] = "3";
		entry_data[2][1] = "00";
		entry_data[2][2] = "タイプ03標準";
		entry_data[2][3] = now_dtm;
		entry_data[2][4] = now_dtm;
		entry_data[2][5] = "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;
		entry_data[2][6] = "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;

		judg_data[2][0] = "3";
		judg_data[2][1] = "00";

		entry_data[3][0] = "4";
		entry_data[3][1] = "00";
		entry_data[3][2] = "タイプ04標準";
		entry_data[3][3] = now_dtm;
		entry_data[3][4] = now_dtm;
		entry_data[3][5] = "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;
		entry_data[3][6] = "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;

		judg_data[3][0] = "4";
		judg_data[3][1] = "00";

		entry_data[4][0] = "5";
		entry_data[4][1] = "00";
		entry_data[4][2] = "タイプ05標準";
		entry_data[4][3] = now_dtm;
		entry_data[4][4] = now_dtm;
		entry_data[4][5] = "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;
		entry_data[4][6] = "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;

		judg_data[4][0] = "5";
		judg_data[4][1] = "00";
		
		A100_InsertUpdateSQL.RUN_SQLS_EU(tgt_table, field_name, entry_data, judg_field, judg_data, non_msg_fg,TgtDB);
		
		ArrayList<String> SearchDeliveryTypeNo = new ArrayList<String>();
		ArrayList<String> SearchDeliveryTypeCd = new ArrayList<String>();
		ArrayList<String> SearchDeliveryTypeName = new ArrayList<String>();
		boolean AllSearch = false;
		
		SearchDeliveryTypeNo = new ArrayList<String>();
		SearchDeliveryTypeNo.add("1");
		Object[][] DeliveryTypeMstRt01 = M100_DeliveryTypeMstRt.DeliveryTypeMstRt(
				SearchDeliveryTypeNo,
				SearchDeliveryTypeCd,
				SearchDeliveryTypeName,
				AllSearch);
		
		SearchDeliveryTypeNo = new ArrayList<String>();
		SearchDeliveryTypeNo.add("2");
		Object[][] DeliveryTypeMstRt02 = M100_DeliveryTypeMstRt.DeliveryTypeMstRt(
				SearchDeliveryTypeNo,
				SearchDeliveryTypeCd,
				SearchDeliveryTypeName,
				AllSearch);
		
		SearchDeliveryTypeNo = new ArrayList<String>();
		SearchDeliveryTypeNo.add("3");
		Object[][] DeliveryTypeMstRt03 = M100_DeliveryTypeMstRt.DeliveryTypeMstRt(
				SearchDeliveryTypeNo,
				SearchDeliveryTypeCd,
				SearchDeliveryTypeName,
				AllSearch);
		
		SearchDeliveryTypeNo = new ArrayList<String>();
		SearchDeliveryTypeNo.add("4");
		Object[][] DeliveryTypeMstRt04 = M100_DeliveryTypeMstRt.DeliveryTypeMstRt(
				SearchDeliveryTypeNo,
				SearchDeliveryTypeCd,
				SearchDeliveryTypeName,
				AllSearch);
		
		SearchDeliveryTypeNo = new ArrayList<String>();
		SearchDeliveryTypeNo.add("5");
		Object[][] DeliveryTypeMstRt05 = M100_DeliveryTypeMstRt.DeliveryTypeMstRt(
				SearchDeliveryTypeNo,
				SearchDeliveryTypeCd,
				SearchDeliveryTypeName,
				AllSearch);
		
		SearchDeliveryType01	= new String[3][DeliveryTypeMstRt01.length+1];
		DeliveryType01 		= new String[3][DeliveryTypeMstRt01.length];
		
		SearchDeliveryType02	= new String[3][DeliveryTypeMstRt02.length+1];
		DeliveryType02 		= new String[3][DeliveryTypeMstRt02.length];
		
		SearchDeliveryType03	= new String[3][DeliveryTypeMstRt03.length+1];
		DeliveryType03 		= new String[3][DeliveryTypeMstRt03.length];
		
		SearchDeliveryType04	= new String[3][DeliveryTypeMstRt04.length+1];
		DeliveryType04 		= new String[3][DeliveryTypeMstRt04.length];
		
		SearchDeliveryType05	= new String[3][DeliveryTypeMstRt05.length+1];
		DeliveryType05 		= new String[3][DeliveryTypeMstRt05.length];
		
		SearchDeliveryType01[0][0] = "未指定";
		SearchDeliveryType01[1][0] = "";
		SearchDeliveryType01[2][0] = "";
		
		SearchDeliveryType02[0][0] = "未指定";
		SearchDeliveryType02[1][0] = "";
		SearchDeliveryType02[2][0] = "";
		
		SearchDeliveryType03[0][0] = "未指定";
		SearchDeliveryType03[1][0] = "";
		SearchDeliveryType03[2][0] = "";
		
		SearchDeliveryType04[0][0] = "未指定";
		SearchDeliveryType04[1][0] = "";
		SearchDeliveryType04[2][0] = "";
		
		SearchDeliveryType05[0][0] = "未指定";
		SearchDeliveryType05[1][0] = "";
		SearchDeliveryType05[2][0] = "";
		
		for(int i=0;i<DeliveryTypeMstRt01.length;i++) {
			SearchDeliveryType01[0][i+1] 	= "" + DeliveryTypeMstRt01[i][M100_DeliveryTypeMstRt.ColDeliveryTypeCd] + ":" + DeliveryTypeMstRt01[i][M100_DeliveryTypeMstRt.ColDeliveryTypeName];
			DeliveryType01[0][i] 				= "" + DeliveryTypeMstRt01[i][M100_DeliveryTypeMstRt.ColDeliveryTypeCd] + ":" + DeliveryTypeMstRt01[i][M100_DeliveryTypeMstRt.ColDeliveryTypeName]; 
			
			SearchDeliveryType01[1][i+1] 	= "" + DeliveryTypeMstRt01[i][M100_DeliveryTypeMstRt.ColDeliveryTypeCd];
			DeliveryType01[1][i] 				= "" + DeliveryTypeMstRt01[i][M100_DeliveryTypeMstRt.ColDeliveryTypeCd]; 
			
			SearchDeliveryType01[2][i+1] 	= "" + DeliveryTypeMstRt01[i][M100_DeliveryTypeMstRt.ColDeliveryTypeName];
			DeliveryType01[2][i] 				= "" + DeliveryTypeMstRt01[i][M100_DeliveryTypeMstRt.ColDeliveryTypeName]; 
		}
		
		for(int i=0;i<DeliveryTypeMstRt02.length;i++) {
			SearchDeliveryType02[0][i+1] 	= "" + DeliveryTypeMstRt02[i][M100_DeliveryTypeMstRt.ColDeliveryTypeCd] + ":" + DeliveryTypeMstRt02[i][M100_DeliveryTypeMstRt.ColDeliveryTypeName];
			DeliveryType02[0][i] 				= "" + DeliveryTypeMstRt02[i][M100_DeliveryTypeMstRt.ColDeliveryTypeCd] + ":" + DeliveryTypeMstRt02[i][M100_DeliveryTypeMstRt.ColDeliveryTypeName]; 
			
			SearchDeliveryType02[1][i+1] 	= "" + DeliveryTypeMstRt02[i][M100_DeliveryTypeMstRt.ColDeliveryTypeCd];
			DeliveryType02[1][i] 				= "" + DeliveryTypeMstRt02[i][M100_DeliveryTypeMstRt.ColDeliveryTypeCd]; 
			
			SearchDeliveryType02[2][i+1] 	= "" + DeliveryTypeMstRt02[i][M100_DeliveryTypeMstRt.ColDeliveryTypeName];
			DeliveryType02[2][i] 				= "" + DeliveryTypeMstRt02[i][M100_DeliveryTypeMstRt.ColDeliveryTypeName]; 
		}
		
		for(int i=0;i<DeliveryTypeMstRt03.length;i++) {
			SearchDeliveryType03[0][i+1] 	= "" + DeliveryTypeMstRt03[i][M100_DeliveryTypeMstRt.ColDeliveryTypeCd] + ":" + DeliveryTypeMstRt03[i][M100_DeliveryTypeMstRt.ColDeliveryTypeName];
			DeliveryType03[0][i] 				= "" + DeliveryTypeMstRt03[i][M100_DeliveryTypeMstRt.ColDeliveryTypeCd] + ":" + DeliveryTypeMstRt03[i][M100_DeliveryTypeMstRt.ColDeliveryTypeName]; 
			
			SearchDeliveryType03[1][i+1] 	= "" + DeliveryTypeMstRt03[i][M100_DeliveryTypeMstRt.ColDeliveryTypeCd];
			DeliveryType03[1][i] 				= "" + DeliveryTypeMstRt03[i][M100_DeliveryTypeMstRt.ColDeliveryTypeCd]; 
			
			SearchDeliveryType03[2][i+1] 	= "" + DeliveryTypeMstRt03[i][M100_DeliveryTypeMstRt.ColDeliveryTypeName];
			DeliveryType03[2][i] 				= "" + DeliveryTypeMstRt03[i][M100_DeliveryTypeMstRt.ColDeliveryTypeName]; 
		}
		
		for(int i=0;i<DeliveryTypeMstRt04.length;i++) {
			SearchDeliveryType04[0][i+1] 	= "" + DeliveryTypeMstRt04[i][M100_DeliveryTypeMstRt.ColDeliveryTypeCd] + ":" + DeliveryTypeMstRt04[i][M100_DeliveryTypeMstRt.ColDeliveryTypeName];
			DeliveryType04[0][i] 				= "" + DeliveryTypeMstRt04[i][M100_DeliveryTypeMstRt.ColDeliveryTypeCd] + ":" + DeliveryTypeMstRt04[i][M100_DeliveryTypeMstRt.ColDeliveryTypeName]; 
			
			SearchDeliveryType04[1][i+1] 	= "" + DeliveryTypeMstRt04[i][M100_DeliveryTypeMstRt.ColDeliveryTypeCd];
			DeliveryType04[1][i] 				= "" + DeliveryTypeMstRt04[i][M100_DeliveryTypeMstRt.ColDeliveryTypeCd]; 
			
			SearchDeliveryType04[2][i+1] 	= "" + DeliveryTypeMstRt04[i][M100_DeliveryTypeMstRt.ColDeliveryTypeName];
			DeliveryType04[2][i] 				= "" + DeliveryTypeMstRt04[i][M100_DeliveryTypeMstRt.ColDeliveryTypeName]; 
		}
		
		for(int i=0;i<DeliveryTypeMstRt05.length;i++) {
			SearchDeliveryType05[0][i+1] 	= "" + DeliveryTypeMstRt05[i][M100_DeliveryTypeMstRt.ColDeliveryTypeCd] + ":" + DeliveryTypeMstRt05[i][M100_DeliveryTypeMstRt.ColDeliveryTypeName];
			DeliveryType05[0][i] 				= "" + DeliveryTypeMstRt05[i][M100_DeliveryTypeMstRt.ColDeliveryTypeCd] + ":" + DeliveryTypeMstRt05[i][M100_DeliveryTypeMstRt.ColDeliveryTypeName]; 
			
			SearchDeliveryType05[1][i+1] 	= "" + DeliveryTypeMstRt05[i][M100_DeliveryTypeMstRt.ColDeliveryTypeCd];
			DeliveryType05[1][i] 				= "" + DeliveryTypeMstRt05[i][M100_DeliveryTypeMstRt.ColDeliveryTypeCd]; 
			
			SearchDeliveryType05[2][i+1] 	= "" + DeliveryTypeMstRt05[i][M100_DeliveryTypeMstRt.ColDeliveryTypeName];
			DeliveryType05[2][i] 				= "" + DeliveryTypeMstRt05[i][M100_DeliveryTypeMstRt.ColDeliveryTypeName]; 
		}
	}
	
	private static void ShimeList() {
		ShimeDateList=new String[3][29];							//1日～28日　末日99のリスト
		
		ShimeDateList[0][ 0] =  "1日";
		ShimeDateList[0][ 1] =  "2日";
		ShimeDateList[0][ 2] =  "3日";
		ShimeDateList[0][ 3] =  "4日";
		ShimeDateList[0][ 4] =  "5日";
		ShimeDateList[0][ 5] =  "6日";
		ShimeDateList[0][ 6] =  "7日";
		ShimeDateList[0][ 7] =  "8日";
		ShimeDateList[0][ 8] =  "9日";
		ShimeDateList[0][ 9] = "10日";
		ShimeDateList[0][10] = "11日";
		ShimeDateList[0][11] = "12日";
		ShimeDateList[0][12] = "13日";
		ShimeDateList[0][13] = "14日";
		ShimeDateList[0][14] = "15日";
		ShimeDateList[0][15] = "16日";
		ShimeDateList[0][16] = "17日";
		ShimeDateList[0][17] = "18日";
		ShimeDateList[0][18] = "19日";
		ShimeDateList[0][19] = "20日";
		ShimeDateList[0][20] = "21日";
		ShimeDateList[0][21] = "22日";
		ShimeDateList[0][22] = "23日";
		ShimeDateList[0][23] = "24日";
		ShimeDateList[0][24] = "25日";
		ShimeDateList[0][25] = "26日";
		ShimeDateList[0][26] = "27日";
		ShimeDateList[0][27] = "28日";
		ShimeDateList[0][28] = "月末";
		
		ShimeDateList[1][ 0] =  "1";
		ShimeDateList[1][ 1] =  "2";
		ShimeDateList[1][ 2] =  "3";
		ShimeDateList[1][ 3] =  "4";
		ShimeDateList[1][ 4] =  "5";
		ShimeDateList[1][ 5] =  "6";
		ShimeDateList[1][ 6] =  "7";
		ShimeDateList[1][ 7] =  "8";
		ShimeDateList[1][ 8] =  "9";
		ShimeDateList[1][ 9] = "10";
		ShimeDateList[1][10] = "11";
		ShimeDateList[1][11] = "12";
		ShimeDateList[1][12] = "13";
		ShimeDateList[1][13] = "14";
		ShimeDateList[1][14] = "15";
		ShimeDateList[1][15] = "16";
		ShimeDateList[1][16] = "17";
		ShimeDateList[1][17] = "18";
		ShimeDateList[1][18] = "19";
		ShimeDateList[1][19] = "20";
		ShimeDateList[1][20] = "21";
		ShimeDateList[1][21] = "22";
		ShimeDateList[1][22] = "23";
		ShimeDateList[1][23] = "24";
		ShimeDateList[1][24] = "25";
		ShimeDateList[1][25] = "26";
		ShimeDateList[1][26] = "27";
		ShimeDateList[1][27] = "28";
		ShimeDateList[1][28] = "99";
		
		ShimeDateList[2][ 0] =  "1日";
		ShimeDateList[2][ 1] =  "2日";
		ShimeDateList[2][ 2] =  "3日";
		ShimeDateList[2][ 3] =  "4日";
		ShimeDateList[2][ 4] =  "5日";
		ShimeDateList[2][ 5] =  "6日";
		ShimeDateList[2][ 6] =  "7日";
		ShimeDateList[2][ 7] =  "8日";
		ShimeDateList[2][ 8] =  "9日";
		ShimeDateList[2][ 9] = "10日";
		ShimeDateList[2][10] = "11日";
		ShimeDateList[2][11] = "12日";
		ShimeDateList[2][12] = "13日";
		ShimeDateList[2][13] = "14日";
		ShimeDateList[2][14] = "15日";
		ShimeDateList[2][15] = "16日";
		ShimeDateList[2][16] = "17日";
		ShimeDateList[2][17] = "18日";
		ShimeDateList[2][18] = "19日";
		ShimeDateList[2][19] = "20日";
		ShimeDateList[2][20] = "21日";
		ShimeDateList[2][21] = "22日";
		ShimeDateList[2][22] = "23日";
		ShimeDateList[2][23] = "24日";
		ShimeDateList[2][24] = "25日";
		ShimeDateList[2][25] = "26日";
		ShimeDateList[2][26] = "27日";
		ShimeDateList[2][27] = "28日";
		ShimeDateList[2][28] = "月末";
	}
	
	private static void AuthorityFG(){
		if("9".equals(A00000_Main.LoginUserAuthorityFG)) {
			SearchAuthorityFG = new String[3][5];		//検索用ユーザー権限区分
			AuthorityFG = new String[3][4];			//設定用ユーザー権限区分
			
			SearchAuthorityFG[0][0] 	= "0:SYS利用者";
			SearchAuthorityFG[1][0] 	= "0";
			SearchAuthorityFG[2][0] 	= "システム利用者";		
			AuthorityFG[0][0] 			= "0:システム利用者";
			AuthorityFG[1][0] 			= "0";
			AuthorityFG[2][0]	 		= "システム利用者";
			
			SearchAuthorityFG[0][1] 	= "1:乗務員";
			SearchAuthorityFG[1][1] 	= "1";
			SearchAuthorityFG[2][1] 	= "乗務員";		
			AuthorityFG[0][1] 			= "1:乗務員";
			AuthorityFG[1][1] 			= "1";
			AuthorityFG[2][1] 			= "乗務員";
			
			SearchAuthorityFG[0][2] 	= "2:荷主ユーザー";
			SearchAuthorityFG[1][2] 	= "2";
			SearchAuthorityFG[2][2] 	= "荷主ユーザー";		
			AuthorityFG[0][2] 			= "2:荷主ユーザー";
			AuthorityFG[1][2] 			= "2";
			AuthorityFG[2][2] 			= "荷主ユーザー";
			
			SearchAuthorityFG[0][3] 	= "9:管理ユーザー";
			SearchAuthorityFG[1][3] 	= "9";
			SearchAuthorityFG[2][3] 	= "管理ユーザー";		
			AuthorityFG[0][3] 			= "9:管理ユーザー";
			AuthorityFG[1][3] 			= "9";
			AuthorityFG[2][3] 			= "管理ユーザー";
			
			SearchAuthorityFG[0][4] 	= "未指定";
			SearchAuthorityFG[1][4] 	= "";
			SearchAuthorityFG[2][4] 	= "";	
		}else {
			SearchAuthorityFG = new String[3][4];		//検索用ユーザー権限区分
			AuthorityFG = new String[3][3];			//設定用ユーザー権限区分
			
			SearchAuthorityFG[0][0] 	= "0:SYS利用者";
			SearchAuthorityFG[1][0] 	= "0";
			SearchAuthorityFG[2][0] 	= "システム利用者";		
			AuthorityFG[0][0] 			= "0:システム利用者";
			AuthorityFG[1][0] 			= "0";
			AuthorityFG[2][0] 			= "システム利用者";
			
			SearchAuthorityFG[0][1] 	= "1:乗務員";
			SearchAuthorityFG[1][1] 	= "1";
			SearchAuthorityFG[2][1] 	= "乗務員";		
			AuthorityFG[0][1] 			= "1:乗務員";
			AuthorityFG[1][1] 			= "1";
			AuthorityFG[2][1] 			= "乗務員";
			
			SearchAuthorityFG[0][2] 	= "2:荷主ユーザー";
			SearchAuthorityFG[1][2] 	= "2";
			SearchAuthorityFG[2][2] 	= "荷主ユーザー";		
			AuthorityFG[0][2] 			= "2:荷主ユーザー";
			AuthorityFG[1][2] 			= "2";
			AuthorityFG[2][2] 			= "荷主ユーザー";
			
			SearchAuthorityFG[0][3] 	= "未指定";
			SearchAuthorityFG[1][3] 	= "";
			SearchAuthorityFG[2][3] 	= "";	
		}
	}
	
	// ==========================================================================
    //  zeusログイン時に始まりの情報を登録する
    // ==========================================================================
	
	//zeusログイン時、基本の取引先荷主グループClGp000を作る
	public static void DefaultClGp() {
		//荷主グループ特に設定されていない場合用にClGp000を作る
		
		String[][] field_name = new String[19][3];
		String[][] entry_data = new String[1][19];
		String[] judg_field = new String[1];
		String[][] judg_data = new String[1][1];
		
		
		String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
		
		Object[][] SetString = {
				 {"ClGpCD"			,"1","0","Key"	,"ClGp000"}					//荷主グループCD
				,{"CLGpName01"		,"1","0",""		,"高天原ホールディングス"}	//荷主表記名
				,{"CLGpName02"		,"1","0",""		,"高天原ホールディングス株式会社（初期設定荷主グループ）"}	//荷主正式名
				,{"CLGpName03"		,"1","0",""		,"高天原ホールディングス"}	//荷主略名
				,{"Post"			,"1","0",""		,"5160023"}					//郵便番号
				,{"Add01"			,"1","0",""		,"三重県伊勢市"}			//住所1
				,{"Add02"			,"1","0",""		,"宇治館町１"}				//住所2
				,{"Add03"			,"1","0",""		,""}						//住所3
				,{"Tel"				,"1","0",""		,"0596241111"}				//電話番号
				,{"Fax"				,"1","0",""		,""}						//FAX
				,{"Mail"			,"1","0",""		,""}						//メールアドレス
				,{"Com01"			,"1","0",""		,""}						//コメント1
				,{"Com02"			,"1","0",""		,""}						//コメント2
				,{"Com03"			,"1","0",""		,""}						//コメント3
				,{"EntryDate"		,"1","0",""		,now_dtm}					//データ登録日時
				,{"UpdateDate"		,"1","0",""		,now_dtm}					//データ更新日時
				,{"EntryUser"		,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}		//登録者コード
				,{"UpdateUser"		,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}		//更新者コード
				,{"PassWord"		,"1","0",""		,""}						//パスワード
				};
		String tgt_table = "KM0031_CLIENT_GROUP";
		String TgtDB = "NANKO";
		int non_msg_fg = 1;
		
		A100_InsertUpdateSQL.InsertUpdateOneRecord(SetString,tgt_table,TgtDB,non_msg_fg);
		
		B100_DefaultVariable.ClGpList();
	}
	
	//zeusログイン時、基本の運送会社　自社SC00000を作る
	public static void DefaultShippingCompany() {
		String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
		
		Object[][] SetString = {
				 {"ShippingCompanyCd"		,"1","0","Key"	,"SC00000"}										//運送会社CD
				,{"ShippingCompanyName01"	,"1","0",""		,"ヘルメス急送"}								//運送会社表記名
				,{"ShippingCompanyName02"	,"1","0",""		,"有限会社ヘルメス急送（初期設定運送会社）"}	//運送会社正式名
				,{"ShippingCompanyName03"	,"1","0",""		,"ヘルメス急送"}								//運送会社略名
				,{"Post"					,"1","0",""		,"0000000"}										//運送会社郵便
				,{"Add01"					,"1","0",""		,"#1202 WalhallaBLD 7-58"}						//運送会社住所1
				,{"Add02"					,"1","0",""		,"Glitnir,Yggdrasill"}							//運送会社住所2
				,{"Add03"					,"1","0",""		,""}											//運送会社住所3
				,{"Tel"						,"1","0",""		,"99999999999"}									//運送会社電話
				,{"Fax"						,"1","0",""		,""}											//運送会社FAX
				,{"Mail"					,"1","0",""		,""}											//運送会社MAIL
				,{"Com01"					,"1","0",""		,""}											//コメント1
				,{"Com02"					,"1","0",""		,""}											//コメント2
				,{"Com03"					,"1","0",""		,""}											//コメント3
				,{"ShimeDate"				,"1","0",""		,"99"}											//締日
				,{"ShimeBasis"				,"1","0",""		,"0"}											//請求基準
				,{"EntryDate"				,"1","0",""		,now_dtm}										//データ登録日時
				,{"UpdateDate"				,"1","0",""		,now_dtm}										//データ更新日時
				,{"EntryUser"				,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}		//登録者コード
				,{"UpdateUser"				,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}		//更新者コード
				,{"PTMSCD"					,"1","0",""		,""}																		//基幹システム連携用傭車コード
				};
		
		String tgt_table = "KM0070_SHIPPINGCOMPANYMST";
		String TgtDB = "NANKO";
		int non_msg_fg = 1;
		
		A100_InsertUpdateSQL.InsertUpdateOneRecord(SetString,tgt_table,TgtDB,non_msg_fg);
		B100_DefaultVariable.ShippingCompanyList();
	}
	
	//zeusログイン時、自分が所属する倉庫マスタ作成
	public static void DefaultWarehouse(){
		
		String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
		Object[][] SetString = {
				 {"WHCD"		,"1","0","Key"	,"0000"}										//倉庫コード
				,{"WHName"		,"1","0",""		,"オリュンポス倉庫（初期設定）"}				//拠点倉庫名
				,{"Post"		,"1","0",""		,"0000000"}										//拠点倉庫郵便番号
				,{"Add01"		,"1","0",""		,"#3202 WalhallaBLD 7-58"}						//拠点倉庫住所1
				,{"Add02"		,"1","0",""		,"Glitnir,Yggdrasill"}							//拠点倉庫住所2
				,{"Tel"			,"1","0",""		,"99999999999"}									//拠点倉庫電話
				,{"Fax"			,"1","0",""		,""}											//拠点倉庫FAX
				,{"Mail"		,"1","0",""		,""}											//拠点倉庫MAIL
				,{"Com01"		,"1","0",""		,""}											//コメント１
				,{"Com02"		,"1","0",""		,""}											//コメント２
				,{"Com03"		,"1","0",""		,""}											//コメント３
				,{"PTMSCD"		,"1","0",""		,""}											//基幹システム連携用CD
				,{"EntryDate"	,"1","0",""		,now_dtm}										//データ登録日時
				,{"UpdateDate"	,"1","0",""		,now_dtm}										//データ更新日時
				,{"EntryUser"	,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}				//登録者コード
				,{"UpdateUser"	,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}				//更新者コード
				};
		String tgt_table = "KM0010_WHMST";
		String TgtDB = "NANKO";
		int non_msg_fg = 1;
		
		A100_InsertUpdateSQL.InsertUpdateOneRecord(SetString,tgt_table,TgtDB,non_msg_fg);
		B100_DefaultVariable.WhList();
		B100_DefaultVariableWarehouse.DefaultVariableWarehouse("0000");
	}
	
	//zeusログイン時、郵便番号0000000作る
	public static void Post0000000(){
		Object[][] SetString = {
				 {"POST"			,"1","0","Key"	,"0000000"}		//倉庫コード
				,{"PREFECTURES"		,"1","0",""		,"Glitnir "}	//拠点倉庫名
				,{"MUNICI01"		,"1","0",""		,"0000000"}		//拠点倉庫郵便番号
				,{"MUNICI02"		,"1","0",""		,"Yggdrasill"}	//拠点倉庫住所1
				,{"MUNICIPALITY_CD"	,"1","0",""		,"00000"}		//拠点倉庫住所2
				};
		String tgt_table = "M0010_PostMst";
		String TgtDB = "POST";
		int non_msg_fg = 1;
		
		A100_InsertUpdateSQL.InsertUpdateOneRecord(SetString,tgt_table,TgtDB,non_msg_fg);
	}
	//zeusログイン時、強制出荷用届け先0000000作る
	public static void ForcedShipmentCD(){
		String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
		String[][] SetString = {
				 {"DECD"			,"1","0","Key"	,"0000000"}		//納品先コード
				,{"DepartmentCd"	,"1","0","Key"	,"0000"}		//部署CD
				,{"DEName01"		,"1","0",""		,"強制出荷"}	//納品先名1
				,{"DEName02"		,"1","0",""		,"強制出荷"}	//納品先名2
				,{"DEName03"		,"1","0",""		,"強制出荷"}	//納品先名3
				,{"Post"			,"1","0",""		,"0000000"}		//納品先郵便
				,{"Add01"			,"1","0",""		,"Walhalla　Glitnir　Yggdrasill"}	//納品先住所1
				,{"Add02"			,"1","0",""		,"",""}		//納品先住所2
				,{"Add03"			,"1","0",""		,""}		//納品先住所3
				,{"Tel"				,"1","0",""		,""}		//納品先電話
				,{"Fax"				,"1","0",""		,""}		//納品先FAX
				,{"Mail"			,"1","0",""		,""}		//納品先MAIL
				,{"Com01"			,"1","0",""		,""}		//コメント1
				,{"Com02"			,"1","0",""		,""}		//コメント2
				,{"Com03"			,"1","0",""		,""}		//コメント3
				,{"PrefecturesCd"	,"1","0",""		,"00"}		//JIS県CD2桁
				,{"MunicipalityCd"	,"1","0",""		,"00000"}	//JIS市区町村CD5桁
				,{"PTMSCD"			,"1","0",""		,""}		//基幹システム発着地コード
				,{"EntryDate"		,"1","0",""		,now_dtm}	//データ登録日時
				,{"UpdateDate"		,"1","0",""		,now_dtm}	//データ更新日時
				,{"EntryUser"		,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}	//登録者コード
				,{"UpdateUser"		,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}	//更新者コード
				,{"FirstClient"		,"1","0",""		,A00000_Main.ClCd}	//登録した荷主CD
				,{"LastClient"		,"1","0",""		,A00000_Main.ClCd}	//更新した荷主CD
				,{"DelFg"			,"1","0",""		,"0"}	//削除区分
		};
		
		String tgt_table = "KM0040_DELIVERYMST";
		String TgtDB = "NYANKO";
		int non_msg_fg = 1;
		A100_InsertUpdateSQL.InsertUpdateOneRecord(SetString,tgt_table,TgtDB,non_msg_fg);
	}
}