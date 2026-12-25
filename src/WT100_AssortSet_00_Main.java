import java.awt.event.ActionEvent;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class WT100_AssortSet_00_Main{
	//配車コース設定
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	
	static final int ColTgtFg					= 0;
	static final int ColTgtDeliCd				= 1;
	static final int ColTgtDeliName			= 2;
	static final int ColTgtDeliAdd			= 3;
	static final int ColTgtWeight				= 4;
	static final int ColTgtSize				= 5;
	static final int ColTgtQty					= 6;
	static final int ColTgtSetCourseCd		= 7;
	static final int ColTgtSetCourseName		= 8;
	static final int ColTgtSetCourseEda		= 9;
	static final int ColTgtSetCourseGpCd		=10;
	static final int ColTgtSetCourseGpName	=11;
	static final int ColTgtDeliPost			=12;
	static final int ColTgtDeliJIS			=13;
	static final int ColTgtSeq					=14;
	
	
	static final int ColSourceBefoureSetKey		= 0;
	static final int ColSourceAfterSetKey		= 1;


	private static Object[][] RtAssortSetMainTgtData(){
		Object[][] Rt	= {
				 {"TgtFg"				,ColTgtFg						,"String"		,"Fg"				,""		}
				,{"TgtDeliCd"			,ColTgtDeliCd					,"String"		,"届先CD"			,""		}
				,{"TgtDeliName"			,ColTgtDeliName				,"String"		,"届先名"			,""		}
				,{"TgtDeliAdd"			,ColTgtDeliAdd				,"String"		,"住所"				,""		}
				,{"TgtWeight"			,ColTgtWeight					,"float"		,"総重量"			,""		}
				,{"TgtSize"				,ColTgtSize					,"float"		,"総サイズ"			,""		}
				,{"TgtQty"				,ColTgtQty						,"int"			,"総個数"			,""		}
				,{"TgtSetCourseCd"		,ColTgtSetCourseCd			,"String"		,"コースCD"			,""		}
				,{"TgtSetCourseName"	,ColTgtSetCourseName			,"String"		,"コース名"			,""		}
				,{"TgtSetCourseEda"		,ColTgtSetCourseEda			,"String"		,"コース枝番"		,""		}
				,{"TgtSetCourseGpCd"	,ColTgtSetCourseGpCd			,"String"		,"コースグループCD"	,""		}
				,{"TgtSetCourseGpName"	,ColTgtSetCourseGpName		,"String"		,"コースグループ名"	,""		}
				,{"TgtDeliPost"			,ColTgtDeliPost				,"String"		,"郵便番号"			,""		}
				,{"TgtDeliJIS"			,ColTgtDeliJIS				,"String"		,"市区町村CD"		,""		}
				,{"TgtSeq"				,ColTgtSeq						,"int"			,"配車KEY"			,"Key"	}
				};
		Rt = B100_LanguageControl.RtControl(Rt);
		return Rt;
	}
	
	
	public static void AssortSet(int x,int y) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		
		//出荷予定日と倉庫を絞り込んで対象候補絞る
		RenewFg = false;
		final JFrame main_fm = B100_FrameParts.FrameCreate(x+10,y+10,600,300,"Corgi00一時配車（コース設定）　WT100_AssortSet_00_Main","HS");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		JButton entry_btn = B100_FrameParts.EntryBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		main_fm.add(entry_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00一時配車（コース設定）.png");
			}
		});
		String TomorrowDate = B100_DateTimeControl.dtmString2(B100_DateTimeControl.ndate_after(B100_DateTimeControl.dtm()[1],1))[0];
		
		//検索条件パネル
		JPanel PN_Search = B100_FrameParts.JPanelSet(10,40,560,200,"White");
		JLabel PN_SearchLabel = B100_FrameParts.JLabelSet(0,0,200,20,"配車対象_絞込条件",11,0);
		PN_Search.add(PN_SearchLabel);
		main_fm.add(PN_Search);
		
		JLabel LB_SearchPlandate	= B100_FrameParts.JLabelSet(  0, 50,150,20,"出荷予定日:"		,11,1);
		JLabel LB_SearchWhCd		= B100_FrameParts.JLabelSet(  0, 75,150,20,"出荷倉庫:"			,11,1);
		JLabel LB_SearchClGpCD		= B100_FrameParts.JLabelSet(  0,100,150,20,"荷主グループ:"		,11,1);
		
		final JFormattedTextField TB_SearchPlandate	= B100_FrameParts.JFormattedTextFieldSet(	150, 50, 70,20,TomorrowDate	,11,0,"YYYY/MM/DD");
		final JComboBox TB_SearchWhCd				= B100_FrameParts.JComboBoxSet(				150, 75,250,20,B100_DefaultVariable.WhList[0],11);
		final JComboBox TB_SearchClGpCD				= B100_FrameParts.JComboBoxSet(				150,100,250,20,B100_DefaultVariable.SearchClGpList[0],11);
		
		TB_SearchWhCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],A00000_Main.ClWh,true));		//倉庫コード
		TB_SearchClGpCD.setSelectedIndex(0);
		
		JButton TB_SearchPlandateAfterBtn   	= B100_FrameParts.BtnSet( 220, 50,40,10,"▲",6);
	    JButton TB_SearchPlandateBeforeBtn   	= B100_FrameParts.BtnSet( 220, 60,40,10,"▼",6);
	    
	    PN_Search.add(LB_SearchPlandate);
	    PN_Search.add(LB_SearchWhCd);
	    PN_Search.add(LB_SearchClGpCD);
		
	    PN_Search.add(TB_SearchPlandate);
	    PN_Search.add(TB_SearchWhCd);
	    PN_Search.add(TB_SearchClGpCD);
		
	    PN_Search.add(TB_SearchPlandateAfterBtn);
	    PN_Search.add(TB_SearchPlandateBeforeBtn);
	    
	    TB_SearchPlandateAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.AfterDateTimeSet(TB_SearchPlandate);
			}
		});
        
	    TB_SearchPlandateBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.BeforeDateTimeSet(TB_SearchPlandate);
			}
		});
		
		RenewFg = true;
		main_fm.setVisible(true);
		
		entry_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					
					String TgtPlandate	= TB_SearchPlandate.getText();
					String TgtWhCd		= B100_DefaultVariable.WhList[1][TB_SearchWhCd.getSelectedIndex()];
					String TgtClGpCD	= B100_DefaultVariable.SearchClGpList[1][TB_SearchClGpCD.getSelectedIndex()];
					
					SetX=main_fm.getX();
					SetY=main_fm.getY();

					main_fm.setVisible(false);
					main_fm.dispose();
					
					AssortSetMain(0,0,TgtPlandate,TgtWhCd,TgtClGpCD);
					
					RenewFg = true;
				}
			}
		});
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();
				
				main_fm.setVisible(false);
				main_fm.dispose();
				A00001_WorkMain.WorkMain(0,0);
			}
		});

	}
	
	private static void AssortSetMain(int x,int y,String TgtPlandate,String TgtWhCd,String TgtClGpCD) {
		RenewFg = false;
		String TomorrowDate = B100_DateTimeControl.dtmString2(B100_DateTimeControl.ndate_after(B100_DateTimeControl.dtm()[1],1))[0];
		if(null==TgtPlandate	|| "".equals(TgtPlandate	)) {TgtPlandate	= TomorrowDate;}
		if(null==TgtWhCd		|| "".equals(TgtWhCd		)) {TgtWhCd		= A00000_Main.ClWh;}
		if(null==TgtClGpCD		|| "".equals(TgtClGpCD		)) {TgtClGpCD	= "";}
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,1200,770,"Corgi00一時配車（コース設定）　WT100_AssortSet_00_Main","HS");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00一時配車（コース設定）.png");
			}
		});
		
		ArrayList<String> DeliCdList	= new ArrayList<String>();
		ArrayList<String> DeliNameList	= new ArrayList<String>();
		ArrayList<String> DeliAddList	= new ArrayList<String>();
		
		//検索条件パネル
		JPanel PN_Search = B100_FrameParts.JPanelSet(10,40,1160,250,"White");
		JLabel PN_SearchLabel = B100_FrameParts.JLabelSet(0,0,200,20,"配車対象_絞込条件",11,0);
		PN_Search.add(PN_SearchLabel);
		main_fm.add(PN_Search);
		
		Object[][] OkuriHdRt 	= OkuriHdRt(TgtPlandate,TgtWhCd,TgtClGpCD);
		Object[][] RtOkuriHdRt	= T100_OkuriHdRt.RtOkuriHdRt();
		
		final Object[][] SetData = new Object[OkuriHdRt.length][RtOkuriHdRt.length+2];
		
		ArrayList<String> TgtDeliCd			= new ArrayList<String>();
		ArrayList<Float> TTgtWeight			= new ArrayList<Float>();
		ArrayList<Float> TTgtSize			= new ArrayList<Float>();
		ArrayList<Integer> TgtQty			= new ArrayList<Integer>();
		ArrayList<String> TgtSetCourseCd	= new ArrayList<String>();
		ArrayList<String> TgtSetCourseEda	= new ArrayList<String>();
		ArrayList<String> TgtSetCourseGpCd	= new ArrayList<String>();
		ArrayList<String> TgtSeq			= new ArrayList<String>();
		
		
		for(int i01=0;i01<OkuriHdRt.length;i01++) {
			for(int i02=0;i02<OkuriHdRt[i01].length;i02++) {
				SetData[i01][i02]	= OkuriHdRt[i01][i02];
			}
		}
		
		RenewFg = true;
		main_fm.setVisible(true);
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();
				
				main_fm.setVisible(false);
				main_fm.dispose();
				AssortSet(0,0);
			}
		});
	}
	
	private static Object[][] OkuriHdRt(String TgtPlandate,String TgtWhCd,String TgtClGpCD){
		ArrayList<String> SearchInvoiceWHCD			= new ArrayList<String>();			//倉庫CD
		ArrayList<String> SearchClGpCD				= new ArrayList<String>();			//荷主グループCD
		ArrayList<String> SearchClCd				= new ArrayList<String>();			//荷主CD
		ArrayList<String> SearchOkuriNo				= new ArrayList<String>();			//送り状番号
		ArrayList<String> SearchClDeliNo			= new ArrayList<String>();			//荷主管理番号
		ArrayList<String> SearchPickupWhCd			= new ArrayList<String>();			//集荷倉庫CD
		ArrayList<String> SearchPurposeFG			= new ArrayList<String>();			//目的フラグ
		ArrayList<String> SearchPlanDateStr			= new ArrayList<String>();			//出荷予定日開始
		ArrayList<String> SearchShipDateStr			= new ArrayList<String>();			//出荷実績日開始
		ArrayList<String> SearchSPPlanDateStr		= new ArrayList<String>();			//着日指定開始
		ArrayList<String> SearchSPDateStr			= new ArrayList<String>();			//着日実績開始
		
		ArrayList<String> SearchPlanDateEnd			= new ArrayList<String>();			//出荷予定日終了
		ArrayList<String> SearchShipDateEnd			= new ArrayList<String>();			//出荷実績日終了
		ArrayList<String> SearchSPPlanDateEnd		= new ArrayList<String>();			//着日指定終了
		ArrayList<String> SearchSPDateEnd			= new ArrayList<String>();			//着日実績終了
		
		ArrayList<Float> SearchTotalWeightMin		= new ArrayList<Float>();			//荷物重量(kg)最小
		ArrayList<Float> SearchTotalSizeMin			= new ArrayList<Float>();			//荷物サイズ最小
		ArrayList<Integer> SearchTotalQtyMin		= new ArrayList<Integer>();			//個口数最小
		
		ArrayList<Float> SearchTotalWeightMax		= new ArrayList<Float>();			//荷物重量(kg)最大
		ArrayList<Float> SearchTotalSizeMax			= new ArrayList<Float>();			//荷物サイズ最大
		ArrayList<Integer> SearchTotalQtyMax		= new ArrayList<Integer>();			//個口数最大
		
		ArrayList<String> SearchDeliveryTypeCd01	= new ArrayList<String>();			//運送タイプ01
		ArrayList<String> SearchDeliveryTypeCd02	= new ArrayList<String>();			//運送タイプ02
		ArrayList<String> SearchDeliveryTypeCd03	= new ArrayList<String>();			//運送タイプ03
		ArrayList<String> SearchDeliveryTypeCd04	= new ArrayList<String>();			//運送タイプ04
		ArrayList<String> SearchDeliveryTypeCd05	= new ArrayList<String>();			//運送タイプ05
		
		ArrayList<Integer> SearchCodFG				= new ArrayList<Integer>();			//代引区分
		ArrayList<Integer> SearchCodPayTotalMin		= new ArrayList<Integer>();			//代引収受金額合計最小
		ArrayList<Integer> SearchCodPayTotalMax		= new ArrayList<Integer>();			//代引収受金額合計最大
		
		ArrayList<Integer> SearchChildrenFG			= new ArrayList<Integer>();			//子伝票区分
		ArrayList<String> SearchParentOkuriNo		= new ArrayList<String>();			//親伝票番号
		
		ArrayList<String> SearchNiokuriCd			= new ArrayList<String>();			//荷送人CD
		ArrayList<String> SearchNiokuriDepartmentCd	= new ArrayList<String>();			//荷送人部署CD
		ArrayList<String> SearchNiokuriName			= new ArrayList<String>();			//荷送人名称
		ArrayList<String> SearchNiokuriPost			= new ArrayList<String>();			//荷送人郵便番号
		ArrayList<String> SearchNiokuriAdd			= new ArrayList<String>();			//荷送人住所
		ArrayList<String> SearchNioKuriTel			= new ArrayList<String>();			//荷送人Tel
		ArrayList<String> SearchNioKuriFax			= new ArrayList<String>();			//荷送人Fax
		ArrayList<String> SearchNioKuriMail			= new ArrayList<String>();			//荷送人Mail
		ArrayList<String> SearchNiokuriMunicCd		= new ArrayList<String>();			//荷送人市区町村CD
		
		ArrayList<String> SearchDeliCd				= new ArrayList<String>();			//届先CD
		ArrayList<String> SearchClDeliCd			= new ArrayList<String>();			//荷主届先CD
		ArrayList<String> SearchDeliDepartmentCd	= new ArrayList<String>();			//届先部署CD
		ArrayList<String> SearchDeliName			= new ArrayList<String>();			//届先名称
		ArrayList<String> SearchDeliPost			= new ArrayList<String>();			//届先郵便番号
		ArrayList<String> SearchDeliAdd				= new ArrayList<String>();			//届先住所
		ArrayList<String> SearchDeliTel				= new ArrayList<String>();			//届先Tel
		ArrayList<String> SearchDeliFax				= new ArrayList<String>();			//届先Fax
		ArrayList<String> SearchDeliMail			= new ArrayList<String>();			//届先Mail
		ArrayList<String> SearchDeliMunicCd			= new ArrayList<String>();			//届先市区町村CD
		
		ArrayList<String> SearchCom					= new ArrayList<String>();			//コメント
		ArrayList<Integer> SearchStatus				= new ArrayList<Integer>();			//運送ステータス
		
		ArrayList<Integer> SearchFeeFixFG			= new ArrayList<Integer>();			//運賃確定フラグ
		ArrayList<Integer> SearchReceiptStampFG		= new ArrayList<Integer>();			//受領印フラグ
		ArrayList<Integer> SearchInvoiceStatus		= new ArrayList<Integer>();			//請求ステータス
		
		ArrayList<Integer> SearchWithOutTaxTotalMin	= new ArrayList<Integer>();			//税別運賃合計最小
		ArrayList<Integer> SearchTotalFeeMin		= new ArrayList<Integer>();			//税込運賃合計税込運賃合計
		ArrayList<String> SearchFeeFixDateStr		= new ArrayList<String>();			//運賃確定日時開始
		ArrayList<String> SearchReceiptStampDateStr	= new ArrayList<String>();			//受領印日時開始
		ArrayList<String> SearchEntryDateStr		= new ArrayList<String>();			//登録日終了
		ArrayList<String> SearchUpdateDateStr		= new ArrayList<String>();			//更新日終了
		
		ArrayList<Integer> SearchWithOutTaxTotalMax	= new ArrayList<Integer>();			//税別運賃合計最大
		ArrayList<Integer> SearchTotalFeeMax		= new ArrayList<Integer>();			//税込運賃合計最大
		ArrayList<String> SearchFeeFixDateEnd		= new ArrayList<String>();			//運賃確定日時終了
		ArrayList<String> SearchReceiptStampDateEnd	= new ArrayList<String>();			//受領印日時終了
		ArrayList<String> SearchEntryDateEnd		= new ArrayList<String>();			//登録日終了
		ArrayList<String> SearchUpdateDateEnd		= new ArrayList<String>();			//更新日終了
		
		ArrayList<String> SearchEntryUser			= new ArrayList<String>();			//登録者
		ArrayList<String> SearchUpdateUser			= new ArrayList<String>();			//更新者
		ArrayList<String> SearchEntryPG				= new ArrayList<String>();			//登録プログラム
		ArrayList<String> SearchUpdatePG			= new ArrayList<String>();			//更新プログラム
		ArrayList<String> SearchUseFeeBasePtCd		= new ArrayList<String>();			//運転計算タリフ
		ArrayList<Integer> SearchWmsStatus			= new ArrayList<Integer>();			//倉庫出荷ステータス
		ArrayList<String> SearchWmsShipDateStr		= new ArrayList<String>();			//倉庫出荷日時開始
		ArrayList<String> SearchWmsShipDateEnd		= new ArrayList<String>();			//倉庫出荷日時終了
		ArrayList<String> SearchCourseGpCd			= new ArrayList<String>();			//配車コースグループコード
		ArrayList<String> SearchCourseCD			= new ArrayList<String>();			//配車コースコード
		ArrayList<Integer> SearchCourseCDEda		= new ArrayList<Integer>();			//配車コースコード枝番
		ArrayList<String> SearchPitGrp				= new ArrayList<String>();			//荷物払出ピットグループ
		ArrayList<String> SearchPit					= new ArrayList<String>();			//荷物払出ピット
		
		ArrayList<String> SearchMsItemCd			= new ArrayList<String>();			//商品CD
		ArrayList<String> SearchMsItemName			= new ArrayList<String>();			//商品名
		
		ArrayList<String> SearchClItemCd			= new ArrayList<String>();			//荷主商品CD
		
		ArrayList<String> SearchMsCategoryCd		= new ArrayList<String>();			//カテゴリCD
		ArrayList<String> SearchMsCategoryName		= new ArrayList<String>();			//カテゴリ名
		ArrayList<String> SearchMsTildFG			= new ArrayList<String>();			//温度区分
		ArrayList<String> SearchMsTildName			= new ArrayList<String>();			//温度区分名
		
		ArrayList<String> SearchMsLot				= new ArrayList<String>();			//ロット指定
		ArrayList<String> SearchMsExpDateStr		= new ArrayList<String>();			//賞味期限指定開始
		ArrayList<String> SearchMsExpDateEnd		= new ArrayList<String>();			//賞味期限指定終了
		ArrayList<Integer> SearchMsPackingType		= new ArrayList<Integer>();			//荷姿タイプ
		boolean AllSearch = false;
		
		if(null!=TgtPlandate	&& !"".equals(TgtPlandate	)) {SearchPlanDateStr.add(TgtPlandate);SearchPlanDateEnd.add(TgtPlandate);}
		if(null!=TgtWhCd		&& !"".equals(TgtWhCd		)) {SearchInvoiceWHCD.add(TgtWhCd);}
		if(null!=TgtClGpCD		&& !"".equals(TgtClGpCD		)) {SearchClGpCD.add(TgtClGpCD);}
		
		Object[][] OkuriHdRt	= T100_OkuriHdRt.OkuriHdRt(
					SearchInvoiceWHCD,			//倉庫CD
					SearchClGpCD,				//荷主グループCD
					SearchClCd,					//荷主CD
					SearchOkuriNo,				//送り状番号
					SearchClDeliNo,				//荷主管理番号
					SearchPickupWhCd,			//集荷倉庫CD
					SearchPurposeFG,			//目的フラグ
					SearchPlanDateStr,			//出荷予定日開始
					SearchShipDateStr,			//出荷実績日開始
					SearchSPPlanDateStr,		//着日指定開始
					SearchSPDateStr,			//着日実績開始
					
					SearchPlanDateEnd,			//出荷予定日終了
					SearchShipDateEnd,			//出荷実績日終了
					SearchSPPlanDateEnd,		//着日指定終了
					SearchSPDateEnd,			//着日実績終了
					
					SearchTotalWeightMin,		//荷物重量(kg)最小
					SearchTotalSizeMin,			//荷物サイズ最小
					SearchTotalQtyMin,			//個口数最小
					
					SearchTotalWeightMax,		//荷物重量(kg)最大
					SearchTotalSizeMax,			//荷物サイズ最大
					SearchTotalQtyMax,			//個口数最大
					
					SearchDeliveryTypeCd01,		//運送タイプ01
					SearchDeliveryTypeCd02,		//運送タイプ02
					SearchDeliveryTypeCd03,		//運送タイプ03
					SearchDeliveryTypeCd04,		//運送タイプ04
					SearchDeliveryTypeCd05,		//運送タイプ05
					
					SearchCodFG,				//代引区分
					SearchCodPayTotalMin,		//代引収受金額合計最小
					SearchCodPayTotalMax,		//代引収受金額合計最大
					
					SearchChildrenFG,			//子伝票区分
					SearchParentOkuriNo,		//親伝票番号
					
					SearchNiokuriCd,			//荷送人CD
					SearchNiokuriDepartmentCd,	//荷送人部署CD
					SearchNiokuriName,			//荷送人名称
					SearchNiokuriPost,			//荷送人郵便番号
					SearchNiokuriAdd,			//荷送人住所
					SearchNioKuriTel,			//荷送人Tel
					SearchNioKuriFax,			//荷送人Fax
					SearchNioKuriMail,			//荷送人Mail
					SearchNiokuriMunicCd,		//荷送人市区町村CD
					
					SearchDeliCd,				//届先CD
					SearchClDeliCd,				//荷主届先CD
					SearchDeliDepartmentCd,		//届先部署CD
					SearchDeliName,				//届先名称
					SearchDeliPost,				//届先郵便番号
					SearchDeliAdd,				//届先住所
					SearchDeliTel,				//届先Tel
					SearchDeliFax,				//届先Fax
					SearchDeliMail,				//届先Mail
					SearchDeliMunicCd,			//届先市区町村CD
					
					SearchCom,					//コメント
					SearchStatus,				//運送ステータス
					
					SearchFeeFixFG,				//運賃確定フラグ
					SearchReceiptStampFG,		//受領印フラグ
					SearchInvoiceStatus,		//請求ステータス
					
					SearchWithOutTaxTotalMin,	//税別運賃合計最小
					SearchTotalFeeMin,			//税込運賃合計最小
					SearchFeeFixDateStr,		//運賃確定日時開始
					SearchReceiptStampDateStr,	//受領印日時開始
					SearchEntryDateStr,			//登録日開始
					SearchUpdateDateStr,		//更新日開始
					
					SearchWithOutTaxTotalMax,	//税別運賃合計最大
					SearchTotalFeeMax,			//税込運賃合計最大
					SearchFeeFixDateEnd,		//運賃確定日時終了
					SearchReceiptStampDateEnd,	//受領印日時終了
					SearchEntryDateEnd,			//登録日終了
					SearchUpdateDateEnd,		//更新日終了
					
					SearchEntryUser,			//登録者
					SearchUpdateUser,			//更新者
					SearchEntryPG,				//登録プログラム
					SearchUpdatePG,				//更新プログラム
					SearchUseFeeBasePtCd,		//運転計算タリフ
					SearchWmsStatus,			//倉庫出荷ステータス
					SearchWmsShipDateStr,		//倉庫出荷日時開始
					SearchWmsShipDateEnd,		//倉庫出荷日時終了
					SearchCourseGpCd,			//配車コースグループコード
					SearchCourseCD,				//配車コースコード
					SearchCourseCDEda,			//配車コースコード枝番
					SearchPitGrp,				//荷物払出ピットグループ
					SearchPit,					//荷物払出ピット
					
					SearchMsItemCd,				//商品CD
					SearchMsItemName,			//商品名
					
					SearchClItemCd,				//荷主商品CD
					
					SearchMsCategoryCd,			//カテゴリCD
					SearchMsCategoryName,		//カテゴリ名
					SearchMsTildFG,				//温度区分
					SearchMsTildName,			//温度区分名
					
					SearchMsLot,				//ロット指定
					SearchMsExpDateStr,			//賞味期限指定開始
					SearchMsExpDateEnd,			//賞味期限指定終了
					SearchMsPackingType,		//荷姿タイプ
					AllSearch);
		
		return OkuriHdRt;
	}
	
	
	
	
}