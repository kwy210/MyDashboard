package com.office.memo;

public class MemoDto {
	
	private int memo_no;
	private String memo_title;
	private String memo_content;
	private String memo_reg_date;
	private String memo_mod_date;
	
	public MemoDto() { }
	
	public MemoDto(int memo_no, String memo_title, String memo_content, String memo_reg_date, String memo_mod_date) 
	
	{	this.memo_no = memo_no;
		this.memo_title = memo_title;
		this.memo_content = memo_content;
		this.memo_reg_date = memo_reg_date;
		this.memo_mod_date = memo_mod_date;
		
	}
	
	public MemoDto(String memo_title, String memo_content) {
		this.memo_title = memo_title;
		this.memo_content = memo_content;
	
	}
	
	public int getMemo_no() {
        return memo_no;
	}
	
	public void setMemo_no(int memo_no) {
        this.memo_no = memo_no;
	}    
    
	 public String getMemo_title() {
	        return memo_title;
	    }

	    public void setMemo_title(String memo_title) {
	        this.memo_title = memo_title;
	    }

	    public String getMemo_content() {
	        return memo_content;
	    }

	    public void setMemo_content(String memo_content) {
	        this.memo_content = memo_content;
	    }

	    public String getMemo_reg_date() {
	        return memo_reg_date;
	    }

	    public void setMemo_reg_date(String memo_reg_date) {
	        this.memo_reg_date = memo_reg_date;
	    }

	    public String getMemo_mod_date() {
	        return memo_mod_date;
	    }

	    public void setMemo_mod_date(String memo_mod_date) {
	        this.memo_mod_date = memo_mod_date;
	    }
	}
