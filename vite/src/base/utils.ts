

export const getFileExt = (fileName: string) => {
    // 正则表达式用于匹配文件名中的最后一个点和之后的所有字符
    const match = /\.([0-9a-z]+)(?:[\?#]|$)/i.exec(fileName);
    // 如果有匹配项，则返回扩展名，否则返回空字符串
    return match ? match[1] : '';
}

